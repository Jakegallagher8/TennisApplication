package edu.pacificu.cs.cs325.tennisapp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Random;

/*
 * implement the set class
 * when a match is saved, the following must be run
 * theMatch.setmMatchWinner (__);
   theMatch.setmPOneFinalScore (__);
   theMatch.setmPTwoFinalScore (__);
 *
 * @author Andrew Zinn
 */
public class Match extends ViewModel
{
  private MutableLiveData<Integer> mUIUpdate;
  private Date mDate;
  private int mPOneFinalScore;
  private int mPTwoFinalScore;
  private int[] mScoreboard;
  private ArrayList<Player> mParticipants;
  private ArrayList<Set> mSets;
  private Player mMatchWinner;
  private float mTemperature;
  private MatchFormat mMatchFormat;
  private int mMUID;
  private Boolean mbMatchComplete;

  /**
   * constructor for the Match class
   *
   */
  public Match () {
    Random random = new Random();
    int randomInt = random.nextInt();

    this.mDate = new Date(System.currentTimeMillis());
    this.mPOneFinalScore = 0;
    this.mPTwoFinalScore = 0;
    this.mScoreboard = new int[2];
    this.mParticipants = new ArrayList<> ();
    this.mSets = new ArrayList<>();
    this.mMatchWinner = null;
    this.mTemperature = 0.0f;
    this.mMUID = randomInt;
    this.mbMatchComplete = false;
    this.mUIUpdate = new MutableLiveData<> ();
    this.mUIUpdate.setValue (0);
  }
  /**
   * add the players to the match
   *
   * @param playerOne - player one in match
   * @param playerTwo - player two in match
   */
  public void addPlayers (Player playerOne, Player playerTwo) {
    this.mParticipants.add(playerOne);
    this.mParticipants.add(playerTwo);
  }

  /**
   * add the players to the match
   *
   * @param theFormat - the format for the match
   */
  public void setFormat (MatchFormat theFormat) {
    this.mMatchFormat = theFormat;
  }

  /**
   * getter for mDate
   *
   * @return mDate
   */
  public Date getmDate ()
  {
    return mDate;
  }

  /**
   * getter for mPOneFinalScore
   *
   * @return mPOneFinalScore
   */
  public int getmPOneFinalScore ()
  {
    return mPOneFinalScore;
  }

  /**
   * getter for mPTwoFinalScore
   *
   * @return mPTwoFinalScore
   */
  public int getmPTwoFinalScore ()
  {
    return mPTwoFinalScore;
  }

  /**
   * getter for mScoreboard
   *
   * @return mScoreboard
   */
  public int[] getmScoreboard ()
  {
    return mScoreboard;
  }

  /**
   * getter for mParticipants
   *
   * @return mParticipants
   */
  public ArrayList<Player> getmParticipants ()
  {
    return mParticipants;
  }

  /**
   * getter for mSets
   *
   * @return mSets
   */
  public ArrayList<Set> getmSets ()
  {
    return mSets;
  }

  /**
   * getter for mMatchWinner
   *
   * @return mMatchWinner
   */
  public Player getmMatchWinner ()
  {
    return mMatchWinner;
  }

  /**
   * getter for mTemperature
   *
   * @return mTemperature
   */
  public float getmTemperature ()
  {
    return mTemperature;
  }

  /**
   * setter for mPOneFinalScore
   *
   * @param mPOneFinalScore - player one final score
   */
  public void setmPOneFinalScore (int mPOneFinalScore)
  {
    this.mPOneFinalScore = mPOneFinalScore;
  }

  /**
   * setter for mPTwoFinalScore
   *
   * @param mPTwoFinalScore - player two final score
   */
  public void setmPTwoFinalScore (int mPTwoFinalScore)
  {
    this.mPTwoFinalScore = mPTwoFinalScore;
  }

  /**
   * setter for mScoreboard
   *
   * @param mScoreboard - the final score of sets and such
   */
  public void setmScoreboard (int[] mScoreboard)
  {
    this.mScoreboard = mScoreboard;
  }

  /**
   * setter for mMatchWinner
   *
   * @param mMatchWinner - the player who won
   */
  public void setmMatchWinner (Player mMatchWinner)
  {
    this.mMatchWinner = mMatchWinner;
  }

  /**
   * setter for mTemperature
   *
   * @param mTemperature - tempurature durng the match
   */
  public void setmTemperature (float mTemperature)
  {
    this.mTemperature = mTemperature;
  }

  /**
   * getter for mMatchFormat
   *
   * @return mMatchFormat
   */
  public MatchFormat getmMatchFormat ()
  {
    return mMatchFormat;
  }

  /**
   * getter for mMUID
   *
   * @return mMUID
   */
  public int getmMUID ()
  {
    return mMUID;
  }

  /**
   * add a set to the match
   *
   */
  public void addSet (Set theSet) {
    mSets.add (theSet);
  }

  /**
   * add a point to the match with all relevant logic
   *
   * @return if the match is completed or not
   */
  public Boolean addPoint (Point thePoint) {
    Boolean gameFinished = false;
    Boolean setFinished = false;
    int gameWin = 4;
    Set currentSet = mSets.get (mSets.size () - 1);
    ArrayList<Game> currentSetGames = currentSet.getmGames ();
    Game currentGame = currentSetGames.get (currentSetGames.size () - 1);
    ArrayList<Point> currentGamePoints = currentGame.getmPoints ();
    Point currentPoint = currentGamePoints.get (currentGamePoints.size () - 1);
    int p1GameScore = currentPoint.getmPOneGameScore ();
    int p2GameScore = currentPoint.getmPTwoGameScore ();
    int gameScoreDiff = p1GameScore - p2GameScore;
    int p1SetScore = currentGame.getmPOneSetScore ();
    int p2SetScore = currentGame.getmPTwoSetScore ();
    int setScoreDiff = p1SetScore - p2SetScore;
    int p1MatchScore = currentSet.getmPOneMatchScore ();
    int p2MatchScore = currentSet.getmPTwoMatchScore ();
    int setsNeededForWin = (this.mMatchFormat.getmNumSets () + 1) / 2;
    int gamesInSet = this.mMatchFormat.getmGamesInSet ();
    int tiebreakTo = this.mMatchFormat.getmTibreakTo ();
    Player currentServer = currentGame.getmServer ();
    Player nonServer;
    if (this.mParticipants.get (0).equals (currentServer)) {
      nonServer = this.mParticipants.get (1);
    } else {
      nonServer = this.mParticipants.get (0);
    }

    //check if the match is completed already before inserting new point
    if (!mbMatchComplete) {
      // check if game is finished
      if (p1GameScore == gameWin || p2GameScore == gameWin) {
        //check advantage
        if (this.mMatchFormat.getMbAdvantage ()) {
          if (gameScoreDiff >= 2 || gameScoreDiff <= -2) {
            gameFinished = true;
          }
        }
        else
        {
          gameFinished = true;
        }
      }

      //check that set is finished
      if (gameFinished) {
        //figure out who won the game so set scores can be updated
        if (gameScoreDiff > 0) {
          p1SetScore++;
          currentGame.setmGameWinner (this.mParticipants.get (0));
        }
        else {
          p2SetScore++;
          currentGame.setmGameWinner (this.mParticipants.get (1));
        }
        currentGame.gameConclusion (p1SetScore, p2SetScore);

        //check if set is complete
        if (p1SetScore == gamesInSet || p2SetScore == gamesInSet) {
          //set may be finished, need to check for lead by 2
          if (setScoreDiff >= 2 || setScoreDiff <= -2) {
            setFinished = true;
          }
          else if (p1SetScore == tiebreakTo || p2SetScore ==tiebreakTo) {
            setFinished = true;
          }
        }
      }

      //if the set finished check if match is complete
      if (setFinished) {
        //update match score
        if (setScoreDiff > 0)
        {
          p1MatchScore++;
          currentSet.setmSetWinner (this.mParticipants.get(0));
        }
        else {
          p2MatchScore++;
          currentSet.setmSetWinner (this.mParticipants.get(1));
        }
        currentSet.setConclusion (p1MatchScore, p2MatchScore);

        if (p1MatchScore == setsNeededForWin || p2MatchScore == setsNeededForWin)
        {
          //a player has won
          //check who won
          if (p1MatchScore == setsNeededForWin) {
            this.mMatchWinner = this.mParticipants.get(0);
          }
          else {
            this.mMatchWinner = this.mParticipants.get(1);
          }
          this.mPOneFinalScore = p1MatchScore;
          this.mPTwoFinalScore = p2MatchScore;
          this.mbMatchComplete = true;
        }
      }
      //if match not complete, update and add relevant data
      if (!this.mbMatchComplete) {
        if (setFinished) {
          Set newSet = new Set (currentSet.getmSetNumInMatch () + 1,
              p1MatchScore, p2MatchScore);
          this.addSet (newSet);

          //if adding new set, then new game must be made
          Game newGame = new Game (0, nonServer, 0,0);
          newSet.addGame (newGame);
          currentGame = newGame;
          currentSet = newSet;
          mUIUpdate.setValue (mUIUpdate.getValue () + 1);
        }
        else if (gameFinished) {
          Game newGame = new Game (currentGame.getmGameInSetNum () + 1,
              nonServer, p1SetScore, p2SetScore);
          currentSet.addGame (newGame);
          currentGame = newGame;
          mUIUpdate.setValue (mUIUpdate.getValue () + 1);
        }
        currentGame.addPoint (thePoint);

      }
    }
    return mbMatchComplete;
  }

  /**
   * allow for the use of an observer
   *
   * @return the data to observe
   */
  public LiveData<Integer> getUiState() {
    return mUIUpdate;
  }
}