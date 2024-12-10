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
  private MatchFormat mMatchFormat;
  private int mMUID;

  private Boolean mbMatchComplete;

  private Boolean mbSavedToDB;

  /**
   * constructor for the Match class
   */
  public Match ()
  {
    Random random = new Random ();
    int randomInt = random.nextInt ();

    this.mDate = new Date (System.currentTimeMillis ());
    this.mPOneFinalScore = 0;
    this.mPTwoFinalScore = 0;
    this.mScoreboard = new int[2];
    this.mParticipants = new ArrayList<> ();
    this.mSets = new ArrayList<> ();
    this.mMatchWinner = null;
    this.mMUID = randomInt;
    this.mbMatchComplete = false;
    this.mUIUpdate = new MutableLiveData<> ();
    this.mUIUpdate.setValue (0);
    this.mbSavedToDB = false;
  }

  /**
   * add the players to the match
   *
   * @param playerOne - player one in match
   * @param playerTwo - player two in match
   */
  public void addPlayers (Player playerOne, Player playerTwo)
  {
    this.mParticipants.add (playerOne);
    this.mParticipants.add (playerTwo);
  }

  /**
   * add the players to the match
   *
   * @param theFormat - the format for the match
   */
  public void setFormat (MatchFormat theFormat)
  {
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
   * getter for mbSavedToDB
   *
   * @return mbSavedToDB
   */
  public Boolean getMbSavedToDB ()
  {
    return mbSavedToDB;
  }

  /**
   * setter for mbSavedToDB
   *
   * @param mbSavedToDB - if the match has been saved to db
   */
  public void setMbSavedToDB (Boolean mbSavedToDB)
  {
    this.mbSavedToDB = mbSavedToDB;
  }

  /**
   * getter for mbMatchComplete
   *
   * @return mbMatchComplete
   */
  public Boolean getMbMatchComplete ()
  {
    return mbMatchComplete;
  }

  /**
   * setter for mbMatchComplete
   *
   * @param mbMatchComplete - if the match has been completed
   */
  public void setMbMatchComplete (Boolean mbMatchComplete)
  {
    this.mbMatchComplete = mbMatchComplete;
  }

  /**
   * add a set to the match
   */
  public void addSet (Set theSet)
  {
    mSets.add (theSet);
  }

  /**
   * add a point to the match with all relevant logic
   *
   * @param thePoint - the point to add
   * @return if a game completed
   */
  public Boolean addPoint (Point thePoint)
  {
    Boolean gameFinished = false;
    Boolean setFinished = false;
    int gameWin = 4;
    Set currentSet = mSets.get (mSets.size () - 1);
    ArrayList<Game> currentSetGames = currentSet.getmGames ();
    Game currentGame = currentSetGames.get (currentSetGames.size () - 1);
    int p1GameScore = thePoint.getmPOneGameScore ();
    int p2GameScore = thePoint.getmPTwoGameScore ();
    int gameScoreDiff = p1GameScore - p2GameScore;
    int p1SetScore = currentGame.getmPOneSetScore ();
    int p2SetScore = currentGame.getmPTwoSetScore ();
    int setScoreDiff = 0;
    int p1MatchScore = currentSet.getmPOneMatchScore ();
    int p2MatchScore = currentSet.getmPTwoMatchScore ();
    int setsNeededForWin = (this.mMatchFormat.getmNumSets () + 1) / 2;
    int gamesInSet = this.mMatchFormat.getmGamesInSet ();
    int tiebreakTo = this.mMatchFormat.getmTibreakTo ();
    Player currentServer = currentGame.getmServer ();
    Player nonServer;
    if (this.mParticipants.get (0).equals (currentServer))
    {
      nonServer = this.mParticipants.get (1);
    }
    else
    {
      nonServer = this.mParticipants.get (0);
    }

    //check if the match is completed already before inserting new point
    if (!mbMatchComplete)
    {
      // check if game is finished
      if (p1GameScore == gameWin || p2GameScore == gameWin)
      {
        //check advantage
        if (this.mMatchFormat.getMbAdvantage ())
        {
          if (gameScoreDiff >= 2 || gameScoreDiff <= -2)
          {
            gameFinished = true;
          }
        }
        else
        {
          gameFinished = true;
        }
      }

      //check that set is finished
      if (gameFinished)
      {
        //figure out who won the game so set scores can be updated
        if (gameScoreDiff > 0)
        {
          p1SetScore++;
          currentGame.setmGameWinner (this.mParticipants.get (0));
        }
        else
        {
          p2SetScore++;
          currentGame.setmGameWinner (this.mParticipants.get (1));
        }
        currentGame.gameConclusion (p1SetScore, p2SetScore);
        setScoreDiff = p1SetScore - p2SetScore;

        //check if set is complete
        if (p1SetScore >= gamesInSet || p2SetScore >= gamesInSet)
        {
          //set may be finished, need to check for lead by 2
          if (setScoreDiff >= 2 || setScoreDiff <= -2)
          {
            setFinished = true;
          }
          else if (p1SetScore == tiebreakTo || p2SetScore == tiebreakTo)
          {
            setFinished = true;
          }
        }
      }

      //if the set finished check if match is complete
      if (setFinished)
      {
        //update match score
        if (setScoreDiff > 0)
        {
          p1MatchScore++;
          currentSet.setmSetWinner (this.mParticipants.get (0));
        }
        else
        {
          p2MatchScore++;
          currentSet.setmSetWinner (this.mParticipants.get (1));
        }
        currentSet.setConclusion (p1MatchScore, p2MatchScore);

        if (p1MatchScore == setsNeededForWin
            || p2MatchScore == setsNeededForWin)
        {
          //a player has won
          //check who won
          if (p1MatchScore == setsNeededForWin)
          {
            this.mMatchWinner = this.mParticipants.get (0);
          }
          else
          {
            this.mMatchWinner = this.mParticipants.get (1);
          }
          this.mPOneFinalScore = p1MatchScore;
          this.mPTwoFinalScore = p2MatchScore;
          this.mbMatchComplete = true;
        }
      }
      //if match not complete, update and add relevant data
      if (!this.mbMatchComplete)
      {
        currentGame.addPoint (thePoint);
        if (setFinished)
        {
          Set newSet = new Set (currentSet.getmSetNumInMatch () + 1,
              p1MatchScore, p2MatchScore);
          this.addSet (newSet);

          //if adding new set, then new game must be made
          Game newGame = new Game (0, nonServer, 0, 0);
          newSet.addGame (newGame);
          currentGame = newGame;
          currentSet = newSet;
          mUIUpdate.setValue (mUIUpdate.getValue () + 1);
        }
        else if (gameFinished)
        {
          Game newGame = new Game (currentGame.getmGameInSetNum () + 1,
              nonServer, p1SetScore, p2SetScore);
          currentSet.addGame (newGame);
          currentGame = newGame;
          mUIUpdate.setValue (mUIUpdate.getValue () + 1);
        }
      }
    }
    return gameFinished;
  }

  /**
   * allow for the use of an observer
   *
   * @return the data to observe
   */
  public LiveData<Integer> getUiState ()
  {
    return mUIUpdate;
  }

  /**
   * calculate a player's first serve percentage
   *
   * @param thePlayer the player to calculate for
   * @return the first serve percentage of the player in the match
   */
  public double calculatePlayerServePercent (Player thePlayer)
  {
    double firstServePercent;
    double totalServes = 0;
    double failedServes = 0;
    String fault = "1";

    for (Set theSet : this.mSets)
    {
      for (Game theGame : theSet.getmGames ())
      {
        for (Point thePoint : theGame.getmPoints ())
        {
          if (theGame.getmServer ().equals (thePlayer))
          {
            totalServes += 1;
            if (thePoint.getmFirstServe () != null && thePoint.getmFirstServe ()
                .equals (fault))
            {
              failedServes += 1;
            }
          }
        }
      }
    }

    if (totalServes != 0)
    {
      firstServePercent = failedServes / totalServes;
    }
    else
    {
      firstServePercent = failedServes / (totalServes + 1);
    }

    return firstServePercent;
  }

  /**
   * calculate a player's with tight won percentage
   *
   * @param thePlayer - the player to calculate for
   * @return the with tight percent for the player
   */
  public double calculateWithTightWon (Player thePlayer)
  {
    double withTightPercent;
    double withTightTotal = 0;
    double withTightWon = 0;
    int gameDiff;

    for (Set theSet : this.mSets)
    {
      for (Game theGame : theSet.getmGames ())
      {
        for (Point thePoint : theGame.getmPoints ())
        {
          gameDiff = theGame.getmPOneSetScore () - theGame.getmPTwoSetScore ();
          if (gameDiff <= 2 && gameDiff >= -2)
          {
            withTightTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              withTightWon += 1;
            }
          }
        }
      }
    }

    if (withTightTotal != 0)
    {
      withTightPercent = withTightWon / withTightTotal;
    }
    else
    {
      withTightPercent = withTightWon / (withTightTotal + 1);
    }

    return withTightPercent;
  }

  /**
   * calculate a player's with lead won percentage
   *
   * @param thePlayer - the player to calculate for
   * @return the with lead percent for the player
   */
  public double calculateWithLeadWon (Player thePlayer)
  {
    double withLeadPercent;
    double withLeadTotal = 0;
    double withLeadWon = 0;
    int gameDiff;

    for (Set theSet : this.mSets)
    {
      for (Game theGame : theSet.getmGames ())
      {
        for (Point thePoint : theGame.getmPoints ())
        {
          gameDiff = theGame.getmPOneSetScore () - theGame.getmPTwoSetScore ();
          if (gameDiff > 2 && thePlayer.equals (this.mParticipants.get (0)))
          {
            withLeadTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              withLeadWon += 1;
            }
          }
          if (gameDiff < -2 && thePlayer.equals (this.mParticipants.get (1)))
          {
            withLeadTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              withLeadWon += 1;
            }
          }
        }
      }
    }

    if (withLeadTotal != 0)
    {
      withLeadPercent = withLeadWon / withLeadTotal;
    }
    else
    {
      withLeadPercent = withLeadWon / (withLeadTotal + 1);
    }

    return withLeadPercent;
  }

  /**
   * calculate a player's with behind won percentage
   *
   * @param thePlayer - the player to calculate for
   * @return the with behind percent for the player
   */
  public double calculateWithBehindWon (Player thePlayer)
  {
    double withBehindPercent;
    double withBehindTotal = 0;
    double withBehindWon = 0;
    int gameDiff;

    for (Set theSet : this.mSets)
    {
      for (Game theGame : theSet.getmGames ())
      {
        for (Point thePoint : theGame.getmPoints ())
        {
          gameDiff = theGame.getmPOneSetScore () - theGame.getmPTwoSetScore ();
          if (gameDiff < -2 && thePlayer.equals (this.mParticipants.get (0)))
          {
            withBehindTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              withBehindWon += 1;
            }
          }
          if (gameDiff > 2 && thePlayer.equals (this.mParticipants.get (1)))
          {
            withBehindTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              withBehindWon += 1;
            }
          }
        }
      }
    }

    if (withBehindTotal != 0)
    {
      withBehindPercent = withBehindWon / withBehindTotal;
    }
    else
    {
      withBehindPercent = withBehindWon / (withBehindTotal + 1);
    }

    return withBehindPercent;
  }

  /**
   * calculate a player's with breakpoint percentage
   *
   * @param thePlayer - the player to calculate for
   * @return the breakpoint percentage for the player
   */
  public double calculateBreakpointPercent (Player thePlayer)
  {
    double breakpointPercent;
    double breakpointTotal = 0;
    double breakpointWon = 0;

    for (Set theSet : this.mSets)
    {
      for (Game theGame : theSet.getmGames ())
      {
        for (Point thePoint : theGame.getmPoints ())
        {
          if (thePoint.getmBreakPoint ())
          {
            breakpointTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              breakpointWon += 1;
            }
          }
        }
      }
    }

    if (breakpointTotal != 0)
    {
      breakpointPercent = breakpointWon / breakpointTotal;
    }
    else
    {
      breakpointPercent = breakpointWon / (breakpointTotal + 1);
    }

    return breakpointPercent;
  }

  /**
   * calculate a player's with deuce percentage
   *
   * @param thePlayer - the player to calculate for
   * @return the deuce percentage for the player
   */
  public double calculateDeucePercent (Player thePlayer)
  {
    double deucePercent;
    double deuceTotal = 0;
    double deuceWon = 0;

    for (Set theSet : this.mSets)
    {
      for (Game theGame : theSet.getmGames ())
      {
        for (Point thePoint : theGame.getmPoints ())
        {
          if (thePoint.getmDeuce ())
          {
            deuceTotal += 1;
            if (thePoint.getmPointWinner ().equals (thePlayer))
            {
              deuceWon += 1;
            }
          }
        }
      }
    }

    if (deuceTotal != 0)
    {
      deucePercent = deuceWon / deuceTotal;
    }
    else
    {
      deucePercent = deuceWon / (deuceTotal + 1);
    }

    return deucePercent;
  }
}