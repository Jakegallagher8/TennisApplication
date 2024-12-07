package edu.pacificu.cs.cs325.tennisapp;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/*
 * implement the MatchFormat class
 *
 * @author Andrew Zinn
 */
public class MatchFormat extends ViewModel
{
  private String mFormatName;
  private String mDescription;
  private String mCode;
  private Integer mNumSets;
  private Boolean mbAdvantage;
  private Integer mGamesInSet;
  private Integer mTibreakTo;
  private Boolean mbSuperTiebreak;

  /**
   * constructor for the MatchFormat class
   *
   */
  public MatchFormat () {
    mDescription = null;
    mCode = null;
    mFormatName = null;
    mbSuperTiebreak = false;
    mbAdvantage = false;
    mTibreakTo = null;
    mGamesInSet = null;
    mNumSets = null;
  }

  /**
   * getter for mFormatName
   *
   * @return mFormatName
   */
  public String getmFormatName ()
  {
    return mFormatName;
  }

  /**
   * getter for mNumSets
   *
   * @return mNumSets
   */
  public Integer getmNumSets ()
  {
    return mNumSets;
  }

  /**
   * getter for mbAdvantage
   *
   * @return mbAdvantage
   */
  public Boolean getMbAdvantage ()
  {
    return mbAdvantage;
  }

  /**
   * getter for mGamesInSet
   *
   * @return mGamesInSet
   */
  public Integer getmGamesInSet ()
  {
    return mGamesInSet;
  }

  /**
   * getter for mTibreakTo
   *
   * @return mTibreakTo
   */
  public Integer getmTibreakTo ()
  {
    return mTibreakTo;
  }

  /**
   * getter for mbSuperTiebreak
   *
   * @return mbSuperTiebreak
   */
  public Boolean getMbSuperTiebreak ()
  {
    return mbSuperTiebreak;
  }

  /**
   * getter for mDescription
   *
   * @return mDescription
   */
  public String getmDescription ()
  {
    return mDescription;
  }

  /**
   * setter for mDescription
   *
   * @param mDescription - the description to set
   */
  public void setmDescription (String mDescription)
  {
    this.mDescription = mDescription;
  }

  /**
   * getter for mCode
   *
   * @return mCode
   */
  public String getmCode ()
  {
    return mCode;
  }

  /**
   * setter for mCode
   *
   * @param mCode - the code to set
   */
  public void setmCode (String mCode)
  {
    this.mCode = mCode;
  }

  /**
   * setter for mFormatName
   *
   * @param mFormatName - the format name
   */
  public void setmFormatName (String mFormatName)
  {
    this.mFormatName = mFormatName;
  }

  /**
   * setter for mNumSets
   *
   * @param mNumSets - the number of sets in match
   */
  public void setmNumSets (int mNumSets)
  {
    this.mNumSets = mNumSets;
  }

  /**
   * setter for mbAdvantage
   *
   * @param mbAdvantage - advantage true false
   */
  public void setMbAdvantage (Boolean mbAdvantage)
  {
    this.mbAdvantage = mbAdvantage;
  }

  /**
   * setter for mGamesInSet
   *
   * @param mGamesInSet - the games in set
   */
  public void setmGamesInSet (int mGamesInSet)
  {
    this.mGamesInSet = mGamesInSet;
  }

  /**
   * setter for mTibreakTo
   *
   * @param mTibreakTo - the tibreak value
   */
  public void setmTibreakTo (int mTibreakTo)
  {
    this.mTibreakTo = mTibreakTo;
  }

  /**
   * setter for mbSuperTiebreak
   *
   * @param mbSuperTiebreak - tiebreak true false
   */
  public void setMbSuperTiebreak (Boolean mbSuperTiebreak)
  {
    this.mbSuperTiebreak = mbSuperTiebreak;
  }
}
