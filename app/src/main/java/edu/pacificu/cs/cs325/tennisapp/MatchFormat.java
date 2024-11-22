package edu.pacificu.cs.cs325.tennisapp;

/*
 * implement the MatchFormat class
 *
 * @author Andrew Zinn
 */
public class MatchFormat
{
  private String mFormatName;
  private int mNumSets;
  private Boolean mbAdvantage;
  private int mGamesInSet;
  private int mTibreakTo;
  private Boolean mbSuperTiebreak;

  /**
   * constructor for the MatchFormat class
   *
   * @param formatName - name of format
   * @param numSets - best of ___ sets
   * @param bAdvantage - does the match use advantage
   * @param gamesPerSet - number of games in a set
   * @param tieBreakTo - tibreak threshold
   * @param bSuperTiebreak - if the match uses supertiebreaks
   */
  public MatchFormat (String formatName, int numSets, Boolean bAdvantage,
      int gamesPerSet, int tieBreakTo, Boolean bSuperTiebreak) {
    mFormatName = formatName;
    mNumSets = numSets;
    mbAdvantage = bAdvantage;
    mGamesInSet = gamesPerSet;
    mTibreakTo = tieBreakTo;
    mbSuperTiebreak = bSuperTiebreak;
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
  public int getmNumSets ()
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
  public int getmGamesInSet ()
  {
    return mGamesInSet;
  }

  /**
   * getter for mTibreakTo
   *
   * @return mTibreakTo
   */
  public int getmTibreakTo ()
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
}
