package edu.pacificu.cs.cs325.tennisapp;

/*
 * implement the Player class
 *
 * @author Andrew Zinn
 */
public class Player
{
  private String mName;
  private Byte[] mPicture;
  private int mYear;
  private String mTeam;
  private String mRank;
  private String mIOC;
  private String mHandedness;

  /**
   * constructor for the Player class
   */
  public Player (String msName)
  {
    this.mName = msName;
    mTeam = null;
    mRank = null;
    mIOC = null;
    mHandedness = null;
  }

  /**
   * getter for player name
   *
   * @return mName
   */
  public String getmName ()
  {
    return mName;
  }
  /**
   * setter for player Name
   *
   * @param mName - the name to set
   */
  public void setmName (String mName)
  {
    this.mName = mName;
  }
  /**
   * getter for player picture
   *
   * @return mPicture
   */
  public Byte[] getmPicture ()
  {
    return mPicture;
  }

  /**
   * setter for player picture
   *
   * @param mPicture - the picture to set
   */
  public void setmPicture (Byte[] mPicture)
  {
    this.mPicture = mPicture;
  }
  /**
   * getter for player Year
   *
   * @return mYear
   */
  public int getmYear ()
  {
    return mYear;
  }

  /**
   * setter for player year
   *
   * @param mYear - the year to set
   */
  public void setmYear (int mYear)
  {
    this.mYear = mYear;
  }
  /**
   * getter for player Team
   *
   * @return mTeam
   */
  public String getmTeam ()
  {
    return mTeam;
  }

  /**
   * setter for player team
   *
   * @param mTeam - the team to set
   */
  public void setmTeam (String mTeam)
  {
    this.mTeam = mTeam;
  }

  /**
   * getter for player Rank
   *
   * @return mRank
   */
  public String getmRank ()
  {
    return mRank;
  }

  /**
   * setter for player rank
   *
   * @param mRank - the team to set
   */
  public void setmRank (String mRank)
  {
    this.mRank = mRank;
  }
  /**
   * getter for player IOC
   *
   * @return mIOC
   */
  public String getmIOC ()
  {
    return mIOC;
  }

  /**
   * setter for player IOC
   *
   * @param mIOC - the team to set
   */
  public void setmIOC (String mIOC)
  {
    this.mIOC = mIOC;
  }

  /**
   * getter for player Handedness
   *
   * @return mHandedness
   */
  public String getmHandedness ()
  {
    return mHandedness;
  }

  /**
   * setter for player Handedness
   *
   * @param mHandedness - the team to set
   */
  public void setmHandedness (String mHandedness)
  {
    this.mHandedness = mHandedness;
  }
}
