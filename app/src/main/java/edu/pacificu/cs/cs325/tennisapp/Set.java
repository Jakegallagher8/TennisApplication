package edu.pacificu.cs.cs325.tennisapp;

import java.util.ArrayList;

/*
 * implement the set class
 *
 * @author Andrew Zinn
 */
public class Set
{
  private int mSetNumInMatch;
  private int mPOneMatchScore;
  private int mPTwoMatchScore;
  private ArrayList<Game> mGames;
  private Player mSetWinner;

  /**
   * constructor for the Game class
   *
   * @param mSetNumInMatch  - set num in match
   * @param mPOneMatchScore - player one score in current match
   * @param mPTwoMatchScore - player two score in current match
   */
  public Set (int mSetNumInMatch, int mPOneMatchScore, int mPTwoMatchScore)
  {
    mGames = new ArrayList<> ();
    this.mSetNumInMatch = mSetNumInMatch;
    this.mPOneMatchScore = mPOneMatchScore;
    this.mPTwoMatchScore = mPTwoMatchScore;
  }

  /**
   * conclude a set
   *
   * @param mPOneMatchScore - player one score in current match
   * @param mPTwoMatchScore - player two score in current match
   */
  public void setConclusion (int mPOneMatchScore, int mPTwoMatchScore)
  {
    this.mPOneMatchScore = mPOneMatchScore;
    this.mPTwoMatchScore = mPTwoMatchScore;
  }

  /**
   * getter for mSetNumInMatch
   *
   * @return mSetNumInMatch
   */
  public int getmSetNumInMatch ()
  {
    return mSetNumInMatch;
  }

  /**
   * getter for mPOneMatchScore
   *
   * @return mPOneMatchScore
   */
  public int getmPOneMatchScore ()
  {
    return mPOneMatchScore;
  }

  /**
   * getter for mPTwoMatchScore
   *
   * @return mPTwoMatchScore
   */
  public int getmPTwoMatchScore ()
  {
    return mPTwoMatchScore;
  }

  /**
   * getter for mGames
   *
   * @return mGames
   */
  public ArrayList<Game> getmGames ()
  {
    return mGames;
  }

  /**
   * getter for mSetWinner
   *
   * @return mSetWinner
   */
  public Player getmSetWinner ()
  {
    return mSetWinner;
  }

  /**
   * setter for mSetWinner
   *
   * @param mSetWinner - the player who won the set
   */
  public void setmSetWinner (Player mSetWinner)
  {
    this.mSetWinner = mSetWinner;
  }

  /**
   * add a game to the set
   *
   * @param gameAdd - the game to add
   */
  public void addGame (Game gameAdd)
  {
    mGames.add (gameAdd);
  }

  /**
   * remove the last game from the set
   *
   * @return the game removed
   */
  public Game removePoint ()
  {
    return mGames.remove (mGames.size () - 1);
  }
}
