package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentScoringSystemBinding;

/**
 * Class that holds functionality for our scoring system fragment
 */
public class ScoringSystemFragment extends Fragment
{
  private FragmentScoringSystemBinding mcBinding;
  private Observer<Integer> mcObserver;
  private Button btnFault;
  private Point currentPoint;
  private Point previousPoint;
  private Player currentServer;
  private Player nonServer;
  private Set currentSet;
  private Game currentGame;
  private MainActivity main;
  private TennisDBDAO theDAO;

  /**
   * Empty constructor required for fragment use
   */
  public ScoringSystemFragment ()
  {
    // Required empty public constructor
  }

  /**
   * On create for our fragment which calls the parent activities on create
   * @param savedInstanceState If the fragment is being re-created from
   * a previous saved state, this is the state.
   */
  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  /**
   * Used to bind our xml values to our code
   * @param inflater The LayoutInflater object that can be used to inflate
   * any views in the fragment,
   * @param container If non-null, this is the parent view that the fragment's
   * UI should be attached to.  The fragment should not add the view itself,
   * but this can be used to generate the LayoutParams of the view.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   *
   * @return the view of the binding in the fragment
   */
  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container,
      Bundle savedInstanceState)
  {
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.
        FragmentScoringSystemBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();
    return view;

  }

  /**
   * Main functionality for our scoring system fragment
   * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   */
  @Override
  public void onViewCreated (@NonNull View view,
      @Nullable Bundle savedInstanceState)
  {
    Boolean bFault = false;
    main = (MainActivity) getActivity ();
    super.onViewCreated (view, savedInstanceState);
    currentPoint = null;

    if (!main.theMatch.getmSets ().isEmpty ())
    {
      currentSet = main.theMatch.getmSets ()
          .get (main.theMatch.getmSets ().size () - 1);
      currentGame = currentSet.getmGames ()
          .get (currentSet.getmGames ().size () - 1);
      currentServer = currentGame.getmServer ();
      scoreSetup ();
      if (currentServer.equals (main.playerOne))
      {
        nonServer = main.playerTwo;
      }
      else
      {
        nonServer = main.playerOne;
      }

      if (!currentGame.getmPoints ().isEmpty ())
      {
        previousPoint = currentGame.getmPoints ()
            .get (currentGame.getmPoints ().size () - 1);
      }
      else
      {
        // no previous points means it is the first point of a match
        previousPoint = new Point (-1, -1);
        previousPoint.setmPOneGameScore (0);
        previousPoint.setmPTwoGameScore (0);
      }
      currentPoint = new Point (previousPoint.getmPointNumber () + 1,
          previousPoint.getmPointIndex () + 1);
      //display points
      buttonSetup (previousPoint);

    }

    //setup observer
    mcObserver = new Observer<Integer> ()
    {
      /**
       * if the points are changed, this will record the changes made to the scoring system from the
       * user
       * @param theInt
       */
      @Override
      public void onChanged (Integer theInt)
      {
        if (!main.theMatch.getmSets ().isEmpty ())
        {
          scoreSetup ();
        }
      }
    };

    main.theMatch.getUiState ().observe (getActivity (), mcObserver);

    mcBinding.btnSave.setOnClickListener ((v) -> {
      if (currentPoint != null && main.theMatch.getMbMatchComplete ())
      {
        ExecutorService cExec = Executors.newSingleThreadExecutor ();
        cExec.execute (() -> {
          theDAO = new TennisDBDAO ();
          theDAO.openDB ();
          theDAO.insertMatch (main.theMatch);
          main.theMatch.setMbSavedToDB (true);

          requireActivity ().runOnUiThread (() -> {
            CharSequence text =
                "Match Saved, buttons will no longer update " + "match";
            int duration = Toast.LENGTH_SHORT;

            Toast toast = Toast.makeText (main, text, duration);
            toast.show ();
          });
        });
      }
      else
      {
        CharSequence text = "Must complete match before saving to database";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText (main, text, duration);
        toast.show ();
      }
    });

    mcBinding.btnAce.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Ace");
        if (currentServer.equals (main.playerOne))
        {
          pointUpdate (main.playerOne);
        }
        else
        {
          pointUpdate (main.playerTwo);
        }
      }
    });

    mcBinding.btnFault.setOnClickListener ((v) -> {
      String faultTrue = "Fault: true";
      String faultFalse = "Fault: false";
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        if (currentPoint.getmFirstServe () == null)
        {
          currentPoint.setmFirstServe ("1");
          currentPoint.setmServeError ("1");
          mcBinding.tvFaultTracker.setText (faultTrue);
        }
        else
        {
          currentPoint.setmResult ("Double Fault");
          mcBinding.tvFaultTracker.setText (faultFalse);
          if (currentServer.equals (main.playerOne))
          {
            pointUpdate (main.playerTwo);
          }
          else
          {
            pointUpdate (main.playerOne);
          }
        }
      }
    });

    mcBinding.btnP1Win.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Winner");
        pointUpdate (main.playerOne);
      }
    });

    mcBinding.btnP1ForcedE.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Forced Error");
        pointUpdate (main.playerOne);
      }
    });

    mcBinding.btnP1UnforcedE.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Unforced Error");
        pointUpdate (main.playerOne);
      }
    });

    mcBinding.btnP1ManScore.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("m");
        pointUpdate (main.playerOne);
      }
    });

    mcBinding.btnP1Penalty.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        //player 2 point
        currentPoint.setmResult ("Penalty");
        pointUpdate (main.playerTwo);
      }
    });

    mcBinding.btnP2Win.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Winner");
        pointUpdate (main.playerTwo);
      }
    });

    mcBinding.btnP2ForcedE.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Forced Error");
        pointUpdate (main.playerTwo);
      }
    });

    mcBinding.btnP2UnforcedE.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Unforced Error");
        pointUpdate (main.playerTwo);
      }
    });

    mcBinding.btnP2ManScore.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("m");
        pointUpdate (main.playerTwo);
      }
    });

    mcBinding.btnP2Penalty.setOnClickListener ((v) -> {
      if (currentPoint != null && !main.theMatch.getMbMatchComplete ()
          && !main.theMatch.getMbSavedToDB ())
      {
        currentPoint.setmResult ("Penalty");
        pointUpdate (main.playerOne);
      }
    });
  }

  /**
   * This will destroy the fragment and the observer used in the scoring system
   */
  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
    mcBinding = null;
    if (mcObserver != null)
    {
      main.theMatch.getUiState ().removeObserver (mcObserver);
    }
  }

  /**
   * decides if a point is a deuce
   *
   * @param thePoint - the point to decide for
   * @return true if is a duece
   */
  private Boolean isDeuce (Point thePoint)
  {
    Boolean isDeuce = false;
    int p1GameScore = thePoint.getmPOneGameScore ();
    int p2GameScore = thePoint.getmPTwoGameScore ();
    int gameScoreDiff = p1GameScore - p2GameScore;

    if ((p1GameScore >= 3 || p2GameScore >= 3) && gameScoreDiff == 0)
    {
      isDeuce = true;
    }

    return isDeuce;
  }

  /**
   * decides if a point is a breakpoint
   *
   * @param thePoint - the point to decide for
   * @return true if is a breakpoint
   */
  private Boolean isBreakpoint (Point thePoint)
  {
    Boolean isBreakpoint = false;
    currentSet = main.theMatch.getmSets ()
        .get (main.theMatch.getmSets ().size () - 1);
    currentGame = currentSet.getmGames ()
        .get (currentSet.getmGames ().size () - 1);
    Player currentServer = currentGame.getmServer ();
    int p1GameScore = thePoint.getmPOneGameScore ();
    int p2GameScore = thePoint.getmPTwoGameScore ();
    int gameScoreDiff = p1GameScore - p2GameScore;

    //if player 1 serving
    if (currentServer.equals (main.playerOne) && p2GameScore >= 3)
    {
      //check for advantage
      if (main.theFormat.getMbAdvantage () && gameScoreDiff == -1)
      {
        isBreakpoint = true;
      }
      else if (p2GameScore != 4)
      {
        isBreakpoint = true;
      }
    }

    //if player 2 serving
    if (currentServer.equals (main.playerTwo) && p1GameScore >= 3)
    {
      //check for advantage
      if (main.theFormat.getMbAdvantage () && gameScoreDiff == 1)
      {
        isBreakpoint = true;
      }
      else if (p1GameScore != 4)
      {
        isBreakpoint = true;
      }
    }

    return isBreakpoint;
  }

  /**
   * setup score display
   */
  private void scoreSetup ()
  {
    ArrayList<Integer> p1SetScores = new ArrayList<> ();
    ArrayList<Integer> p2SetScores = new ArrayList<> ();
    String serverName = "Server: ";
    if (!main.theMatch.getmSets ().isEmpty ())
    {
      serverName += currentServer.getmName ();
    }
    String faultValue = "Fault: false";

    //setup set score display
    if (main.theFormat != null && main.theFormat.getmNumSets () != null)
    {
      for (Set set : main.theMatch.getmSets ())
      {
        Game finalGame = set.getmGames ().get (set.getmGames ().size () - 1);
        p1SetScores.add (finalGame.getmPOneSetScore ());
        p2SetScores.add (finalGame.getmPTwoSetScore ());
      }

      for (int i = p1SetScores.size (); i < main.theFormat.getmNumSets (); i++)
      {
        p1SetScores.add (0);
        p2SetScores.add (0);
      }

      StringBuilder p1ScoreDisplayBuilder = new StringBuilder ();
      StringBuilder p2ScoreDisplayBuilder = new StringBuilder ();

      p1ScoreDisplayBuilder.append (main.playerOne.getmName ());
      p1ScoreDisplayBuilder.append (" : ");
      p2ScoreDisplayBuilder.append (main.playerTwo.getmName ());
      p2ScoreDisplayBuilder.append (" : ");

      for (int i = 0; i < main.theFormat.getmNumSets () - 1; i++)
      {
        p1ScoreDisplayBuilder.append (p1SetScores.get (i)).append (" - ");
        p2ScoreDisplayBuilder.append (p2SetScores.get (i)).append (" - ");
      }
      p1ScoreDisplayBuilder.append (p1SetScores.get (p1SetScores.size () - 1));
      p2ScoreDisplayBuilder.append (p2SetScores.get (p1SetScores.size () - 1));
      String p1ScoreDisplay = p1ScoreDisplayBuilder.toString ();
      String p2ScoreDisplay = p2ScoreDisplayBuilder.toString ();

      mcBinding.tvP1SetScores.setText (p1ScoreDisplay);
      mcBinding.tvP2SetScores.setText (p2ScoreDisplay);
      mcBinding.tvP1TitleName.setText (main.playerOne.getmName ());
      mcBinding.tvP2TitleName.setText (main.playerTwo.getmName ());
      mcBinding.tvServerTracker.setText (serverName);
      mcBinding.tvFaultTracker.setText (faultValue);
    }
  }

  /**
   * setup button points display
   *
   * @param thePoint - the point to change to button values to match
   */
  private void buttonSetup (Point thePoint)
  {
    int p1Score = thePoint.getmPOneGameScore ();
    int p2Score = thePoint.getmPTwoGameScore ();
    int scoreDiff = p1Score - p2Score;
    ArrayList<Integer> pointArray = new ArrayList<> ();
    pointArray.add (0);
    pointArray.add (15);
    pointArray.add (30);
    pointArray.add (40);

    if (p1Score <= 2 || p2Score <= 2)
    {
      if (p1Score >= 4 || p2Score >= 4)
      {
        mcBinding.btnP1ManScore.setText (String.valueOf (0));
        mcBinding.btnP2ManScore.setText (String.valueOf (0));
      }
      else
      {
        mcBinding.btnP1ManScore.setText (
            String.valueOf (pointArray.get (p1Score)));
        mcBinding.btnP2ManScore.setText (
            String.valueOf (pointArray.get (p2Score)));
      }
    }
    else if (scoreDiff >= 1)
    {
      mcBinding.btnP1ManScore.setText (String.valueOf (pointArray.get (3)));
      mcBinding.btnP2ManScore.setText (String.valueOf (pointArray.get (2)));
    }
    else if (scoreDiff <= -1)
    {
      mcBinding.btnP1ManScore.setText (String.valueOf (pointArray.get (2)));
      mcBinding.btnP2ManScore.setText (String.valueOf (pointArray.get (3)));
    }
    else
    {
      mcBinding.btnP1ManScore.setText (String.valueOf (pointArray.get (3)));
      mcBinding.btnP2ManScore.setText (String.valueOf (pointArray.get (3)));
    }
  }

  /**
   * update points and reset previous and current
   */
  private void updatePoints ()
  {
    Boolean gameCompleted;
    gameCompleted = main.theMatch.addPoint (currentPoint);
    previousPoint = currentPoint;
    currentPoint = new Point (previousPoint.getmPointNumber () + 1,
        previousPoint.getmPointIndex () + 1);
    if (gameCompleted)
    {
      previousPoint = new Point (-1, previousPoint.getmPointIndex ());
      previousPoint.setmPOneGameScore (0);
      previousPoint.setmPTwoGameScore (0);
      currentSet = main.theMatch.getmSets ()
          .get (main.theMatch.getmSets ().size () - 1);
      currentGame = currentSet.getmGames ()
          .get (currentSet.getmGames ().size () - 1);
      scoreSetup ();
      currentServer = currentGame.getmServer ();
      if (main.theMatch.getMbMatchComplete ())
      {
        CharSequence text =
            "Match Completed, buttons will no longer update " + "match";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText (main, text, duration);
        toast.show ();
      }
      if (currentServer.equals (main.playerOne))
      {
        nonServer = main.playerTwo;
      }
      else
      {
        nonServer = main.playerOne;
      }
    }
    buttonSetup (previousPoint);
  }

  /**
   * update point data before being inserted to db
   */
  private void pointUpdate (Player pointWinner)
  {
    if (pointWinner.equals (main.playerOne))
    {
      currentPoint.setmPOneGameScore (previousPoint.getmPOneGameScore () + 1);
      currentPoint.setmPTwoGameScore (previousPoint.getmPTwoGameScore ());
      currentPoint.setmPointWinner (main.playerOne);
    }
    else
    {
      currentPoint.setmPOneGameScore (previousPoint.getmPOneGameScore ());
      currentPoint.setmPTwoGameScore (previousPoint.getmPTwoGameScore () + 1);
      currentPoint.setmPointWinner (main.playerTwo);
    }
    currentPoint.setmBreakPoint (isBreakpoint (currentPoint));
    currentPoint.setmDeuce (isDeuce (currentPoint));
    updatePoints ();
  }
}