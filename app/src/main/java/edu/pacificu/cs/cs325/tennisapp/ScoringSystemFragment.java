package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentScoringSystemBinding;

public class ScoringSystemFragment extends Fragment
{
  private FragmentScoringSystemBinding mcBinding;
  private Observer<Integer> mcObserver;

  public ScoringSystemFragment ()
  {
    // Required empty public constructor
  }

  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
  {
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentScoringSystemBinding.inflate(
        getLayoutInflater());
    View view = mcBinding.getRoot();
    return view;

  }

  @Override
  public void onViewCreated (@NonNull View view,
      @Nullable Bundle savedInstanceState)
  {
    MainActivity main = (MainActivity)getActivity ();
    super.onViewCreated (view, savedInstanceState);
    Set currentSet = main.theMatch.getmSets ().get
        (main.theMatch.getmSets ().size () - 1);
    Game currentGame = currentSet.getmGames ().get
        (currentSet.getmGames ().size () - 1);
    Point previousPoint;
    Point currentPoint;
    ArrayList<Integer> p1SetScores = new ArrayList<> ();
    ArrayList<Integer> p2SetScores = new ArrayList<> ();

    //setup observer
    mcObserver = new Observer<Integer> ()
    {
      @Override
      public void onChanged (Integer theInt)
      {
        //things to change here
      }
    };
    main.theMatch.getUiState ().observe (getActivity (), mcObserver);

    if (!currentGame.getmPoints ().isEmpty ()) {
      previousPoint = currentGame.getmPoints ().get
          (currentGame.getmPoints ().size () - 1);
    }
    else {
      // no previous points means it is the first point of a match
      previousPoint = new Point (0,0,
          -1,-1);
    }

    //setup set score display
    if (main.theFormat.getmNumSets () != null) {
      for (Set set : main.theMatch.getmSets ()) {
        Game finalGame = set.getmGames ().get (set.getmGames ().size () - 1);
        p1SetScores.add (finalGame.getmPOneSetScore ());
        p2SetScores.add (finalGame.getmPTwoSetScore ());
      }

      for (int i = p1SetScores.size (); i < main.theFormat.getmNumSets (); i++) {
        p1SetScores.add (0);
        p2SetScores.add (0);
      }

      StringBuilder p1ScoreDisplayBuilder = new StringBuilder ();
      StringBuilder p2ScoreDisplayBuilder = new StringBuilder ();

      p1ScoreDisplayBuilder.append (main.playerOne.getmName ());
      p1ScoreDisplayBuilder.append (" : ");
      p2ScoreDisplayBuilder.append (main.playerTwo.getmName ());
      p2ScoreDisplayBuilder.append (" : ");

      for (int i = 0; i < main.theFormat.getmNumSets () - 1;
           i++) {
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
    }

    mcBinding.btnSave.setOnClickListener ((v) -> {
      // insert to db
    });

    mcBinding.btnAce.setOnClickListener ((v) -> {

    });

    mcBinding.btnFault.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1Win.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1ForcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1UnforcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1ManScore.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1Penalty.setOnClickListener ((v) -> {
      //player 2 point
    });

    mcBinding.btnP2Win.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2ForcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2UnforcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2ManScore.setOnClickListener ((v) -> {
      //player 2 point
    });

    mcBinding.btnP2Penalty.setOnClickListener ((v) -> {
      //player 1 point
    });

  }

  @Override
  public void onDestroyView ()
  {
    MainActivity main = (MainActivity)getActivity ();
    super.onDestroyView ();
    mcBinding = null;
    main.theMatch.getUiState ().removeObserver (mcObserver);
  }

  /**
   * decides if a point is a deuce
   *
   * @param thePoint - the point to decide for
   * @return true if is a duece
   */
  private Boolean isDeuce (Point thePoint) {
    Boolean isDeuce = false;
    int p1GameScore = thePoint.getmPOneGameScore ();
    int p2GameScore = thePoint.getmPTwoGameScore ();
    int gameScoreDiff = p1GameScore - p2GameScore;

    if ((p1GameScore >= 3 || p2GameScore >= 3) && gameScoreDiff == 0) {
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
  private Boolean isBreakpoint (Point thePoint) {
    Boolean isBreakpoint = false;
    MainActivity main = (MainActivity)getActivity ();
    Set currentSet = main.theMatch.getmSets ().get
        (main.theMatch.getmSets ().size () - 1);
    Game currentGame = currentSet.getmGames ().get
        (currentSet.getmGames ().size () - 1);
    Player currentServer = currentGame.getmServer ();
    int p1GameScore = thePoint.getmPOneGameScore ();
    int p2GameScore = thePoint.getmPTwoGameScore ();
    int gameScoreDiff = p1GameScore - p2GameScore;

    //if player 1 serving
    if (currentServer.equals (main.playerOne) && p2GameScore >= 3) {
      //check for advantage
      if (main.theFormat.getMbAdvantage () && gameScoreDiff == -1) {
        isBreakpoint = true;
      }
    }

    //if player 2 serving
    if (currentServer.equals (main.playerTwo) && p1GameScore >= 3) {
      //check for advantage
      if (main.theFormat.getMbAdvantage () && gameScoreDiff == 1) {
        isBreakpoint = true;
      }
    }

    return isBreakpoint;
  }

  /**
   * setup score display
   *
   */
  private void scoreSetup () {

  }

}