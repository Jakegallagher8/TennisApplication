package edu.pacificu.cs.cs325.tennisapp;

import java.sql.Timestamp;
import java.util.ArrayList;

/*
 * implement the set class
 *
 * @author Andrew Zinn
 */
public class Match
{
  private Timestamp mDate;
  private int mPOneFinalScore;
  private int mPTwoFinalScore;
  private int[] mScoreboard;
  private ArrayList<Player> mParticipants;
  private ArrayList<Set> mSets;
  private Player mMatchWinner;
  private float mTemperature;
  private MatchFormat mMatchFormat;

  /**
   * constructor for the Match class
   *
   * @param playerOne - player one in match
   * @param playerTwo - player two in match
   */
  public Match(Player playerOne, Player playerTwo, MatchFormat theFormat) {
    this.mDate = new Timestamp (System.currentTimeMillis());
    this.mPOneFinalScore = 0;
    this.mPTwoFinalScore = 0;
    this.mScoreboard = new int[2];
    this.mParticipants = new ArrayList<> ();
    this.mParticipants.add(playerOne);
    this.mParticipants.add(playerTwo);
    this.mSets = new ArrayList<>();
    this.mMatchWinner = null;
    this.mTemperature = 0.0f;
    this.mMatchFormat = theFormat;
  }

  /**
   * getter for mDate
   *
   * @return mDate
   */
  public Timestamp getmDate ()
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
}
