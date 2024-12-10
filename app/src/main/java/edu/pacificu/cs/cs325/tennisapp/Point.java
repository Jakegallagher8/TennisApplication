package edu.pacificu.cs.cs325.tennisapp;

import java.sql.Date;
import java.sql.Timestamp;

/*
 * implement the Player class
 *
 * @author Andrew Zinn
 */
public class Point
{
  private Integer mPOneGameScore;
  private Integer mPTwoGameScore;
  private int mPointNumber;
  private int mPointIndex;
  private Date mUts;
  private String mResult;
  private String mHand;
  private String mStroke;
  private String mTennisCode;
  private String mFirstServe;
  private String mServeError;
  private Boolean mBreakPoint;
  private Boolean mDeuce;
  private int[] mRally;
  private Player mPointWinner;
  private int mBallLocationX;
  private int mBallLocationY;

  /**
   * constructor for the Point class
   *
   * @param PointNumber - point number in game
   * @param PointIndex  - point number in match
   */
  public Point (int PointNumber, int PointIndex)
  {
    this.mUts = new Date (System.currentTimeMillis ());
    this.mPOneGameScore = null;
    this.mPTwoGameScore = null;
    this.mPointNumber = PointNumber;
    this.mPointIndex = PointIndex;
    mBreakPoint = false;
    mDeuce = false;
    mFirstServe = null;
    mTennisCode = "t";
    mResult = "m";
    mStroke = null;
    mHand = null;
    mServeError = null;
  }

  /**
   * getter for mPOneGameScore
   *
   * @return mPOneGameScore
   */
  public int getmPOneGameScore ()
  {
    return mPOneGameScore;
  }

  /**
   * setter for mPOneGameScore
   *
   * @param mPOneGameScore - the score to set
   */
  public void setmPOneGameScore (int mPOneGameScore)
  {
    this.mPOneGameScore = mPOneGameScore;
  }

  /**
   * getter for mPTwoGameScore
   *
   * @return mPTwoGameScore
   */
  public int getmPTwoGameScore ()
  {
    return mPTwoGameScore;
  }

  /**
   * setter for mPTwoGameScore
   *
   * @param mPTwoGameScore - the score to set
   */
  public void setmPTwoGameScore (int mPTwoGameScore)
  {
    this.mPTwoGameScore = mPTwoGameScore;
  }

  /**
   * getter for mPointNumber
   *
   * @return mPointNumber
   */
  public int getmPointNumber ()
  {
    return mPointNumber;
  }

  /**
   * setter for mPointNumber
   *
   * @param mPointNumber - the number to set
   */
  public void setmPointNumber (int mPointNumber)
  {
    this.mPointNumber = mPointNumber;
  }

  /**
   * getter for mPointIndex
   *
   * @return mPointIndex
   */
  public int getmPointIndex ()
  {
    return mPointIndex;
  }

  /**
   * setter for mPointIndex
   *
   * @param mPointIndex - the number to set
   */
  public void setmPointIndex (int mPointIndex)
  {
    this.mPointIndex = mPointIndex;
  }

  /**
   * getter for mUts
   *
   * @return mUts
   */
  public Date getmUts ()
  {
    return mUts;
  }

  /**
   * setter for mUts
   *
   * @param mUts - the timestamp to set
   */
  public void setmUts (Date mUts)
  {
    this.mUts = mUts;
  }

  /**
   * getter for mResult
   *
   * @return mResult
   */
  public String getmResult ()
  {
    return mResult;
  }

  /**
   * setter for mResult
   *
   * @param mResult - the result to set
   */
  public void setmResult (String mResult)
  {
    this.mResult = mResult;
  }

  /**
   * getter for mHand
   *
   * @return mHand
   */
  public String getmHand ()
  {
    return mHand;
  }

  /**
   * setter for mHand
   *
   * @param mHand - the hand to set
   */
  public void setmHand (String mHand)
  {
    this.mHand = mHand;
  }

  /**
   * getter for mStroke
   *
   * @return mStroke
   */
  public String getmStroke ()
  {
    return mStroke;
  }

  /**
   * setter for mStroke
   *
   * @param mStroke - the stroke to set
   */
  public void setmStroke (String mStroke)
  {
    this.mStroke = mStroke;
  }

  /**
   * getter for mTennisCode
   *
   * @return mTennisCode
   */
  public String getmTennisCode ()
  {
    return mTennisCode;
  }

  /**
   * setter for mTennisCode
   *
   * @param mTennisCode - the tennisCode to set
   */
  public void setmTennisCode (String mTennisCode)
  {
    this.mTennisCode = mTennisCode;
  }

  /**
   * getter for mFirstServe
   *
   * @return mFirstServe
   */
  public String getmFirstServe ()
  {
    return mFirstServe;
  }

  /**
   * setter for mFirstServe
   *
   * @param mFirstServe - did they win the point on first serve
   */
  public void setmFirstServe (String mFirstServe)
  {
    this.mFirstServe = mFirstServe;
  }

  /**
   * getter for mRally
   *
   * @return mRally
   */
  public int[] getmRally ()
  {
    return mRally;
  }

  /**
   * setter for mRally
   *
   * @param mRally - the number of rallys in a point
   */
  public void setmRally (int[] mRally)
  {
    this.mRally = mRally;
  }

  /**
   * getter for mPointWinner
   *
   * @return mPointWinner
   */
  public Player getmPointWinner ()
  {
    return mPointWinner;
  }

  /**
   * setter for mPointWinner
   *
   * @param mPointWinner - the player who won the point
   */
  public void setmPointWinner (Player mPointWinner)
  {
    this.mPointWinner = mPointWinner;
  }

  /**
   * getter for mBallLocationX
   *
   * @return mBallLocationX
   */
  public int getmBallLocationX ()
  {
    return mBallLocationX;
  }

  /**
   * setter for mBallLocationX
   *
   * @param mBallLocationX - the x location of the ball
   */
  public void setmBallLocationX (int mBallLocationX)
  {
    this.mBallLocationX = mBallLocationX;
  }

  /**
   * getter for mBallLocationY
   *
   * @return mBallLocationY
   */
  public int getmBallLocationY ()
  {
    return mBallLocationY;
  }

  /**
   * setter for mBallLocationY
   *
   * @param mBallLocationY - the y location of the ball
   */
  public void setmBallLocationY (int mBallLocationY)
  {
    this.mBallLocationY = mBallLocationY;
  }

  /**
   * getter for mServeError
   *
   * @return mServeError
   */
  public String getmServeError ()
  {
    return mServeError;
  }

  /**
   * setter for mServeError
   *
   * @param mServeError - did they win the point on first serve
   */
  public void setmServeError (String mServeError)
  {
    this.mServeError = mServeError;
  }

  /**
   * getter for mBreakPoint
   *
   * @return mBreakPoint
   */
  public Boolean getmBreakPoint ()
  {
    return mBreakPoint;
  }

  /**
   * setter for mBreakpoint
   *
   * @param bBreakpoint - is the point a breakpoint
   */
  public void setmBreakPoint (Boolean bBreakpoint)
  {
    this.mBreakPoint = bBreakpoint;
  }

  /**
   * getter for mDeuce
   *
   * @return mDeuce
   */
  public Boolean getmDeuce ()
  {
    return mDeuce;
  }

  /**
   * setter for mDeuce
   *
   * @param bDeuce - is the point a deuce
   */
  public void setmDeuce (Boolean bDeuce)
  {
    this.mDeuce = bDeuce;
  }
}
