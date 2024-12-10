package edu.pacificu.cs.cs325.tennisapp;

import java.util.ArrayList;

/**
 * implement the Game class
 *
 * @author Andrew Zinn
 */
public class Game
{
  private Player mServer;
  private int mGameInSetNum;
  private int mPOneSetScore;
  private int mPTwoSetScore;
  private ArrayList<Point> mPoints;
  private Player mGameWinner;

  /**
   * constructor for the Game class
   *
   * @param GameInSetNum - game num in set
   * @param Server       - server for the game
   * @param POneSetScore - player one score in current set
   * @param PTwoSetScore - player two score in current set
   */
  public Game (int GameInSetNum, Player Server, int POneSetScore,
      int PTwoSetScore)
  {
    this.mGameInSetNum = GameInSetNum;
    this.mServer = Server;
    this.mPoints = new ArrayList<> ();
    this.mPOneSetScore = POneSetScore;
    this.mPTwoSetScore = PTwoSetScore;
  }

  /**
   * conclusion for a game
   *
   * @param POneSetScore - player one score in current set
   * @param PTwoSetScore - player two score in current set
   */
  public void gameConclusion (int POneSetScore, int PTwoSetScore)
  {
    this.mPOneSetScore = POneSetScore;
    this.mPTwoSetScore = PTwoSetScore;
  }

  /**
   * getter for Seving player
   *
   * @return mServer
   */
  public Player getmServer ()
  {
    return mServer;
  }

  /**
   * getter for mGameInSetNum
   *
   * @return mGameInSetNum
   */
  public int getmGameInSetNum ()
  {
    return mGameInSetNum;
  }

  /**
   * getter for mPOneSetScore
   *
   * @return mPOneSetScore
   */
  public int getmPOneSetScore ()
  {
    return mPOneSetScore;
  }

  /**
   * getter for mPTwoSetScore
   *
   * @return mPTwoSetScore
   */
  public int getmPTwoSetScore ()
  {
    return mPTwoSetScore;
  }

  /**
   * getter for mPoints
   *
   * @return mPoints
   */
  public ArrayList<Point> getmPoints ()
  {
    return mPoints;
  }

  /**
   * getter for mGameWinner
   *
   * @return mGameWinner
   */
  public Player getmGameWinner ()
  {
    return mGameWinner;
  }

  /**
   * setter for mGameWinner
   *
   * @param mGameWinner - the winner of the point
   */
  public void setmGameWinner (Player mGameWinner)
  {
    this.mGameWinner = mGameWinner;
  }

  /**
   * add a point to the game
   *
   * @param pointAdd - the point to add
   */
  public void addPoint (Point pointAdd)
  {
    mPoints.add (pointAdd);
  }

  /**
   * remove the last point from the game
   *
   * @return the point removed
   */
  public Point removePoint ()
  {
    return mPoints.remove (mPoints.size () - 1);
  }

}
