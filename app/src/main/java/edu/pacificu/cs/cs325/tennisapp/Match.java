package edu.pacificu.cs.cs325.tennisapp;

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
}
