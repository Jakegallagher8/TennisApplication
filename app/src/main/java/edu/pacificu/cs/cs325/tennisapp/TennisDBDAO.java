package edu.pacificu.cs.cs325.tennisapp;

import static java.lang.Double.NaN;

import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/*
 * implement the TennisDBDAO class
 *
 * @author Andrew Zinn
 */
public class TennisDBDAO
{
  private final String LOG_TAG = "DBDAO";
  private Connection dbConn;

  /**
   * constructor for the TennisDBDAO class
   * Does not initiate the connection because that is what open is for
   */
  public TennisDBDAO ()
  {

  }

  /**
   * opens the database connection
   */
  //add open and close functions
  public void openDB ()
  {
    try
    {
      dbConn = DriverManager.getConnection (
          "jdbc:mysql://10.0.2.2:3306/TennisDB", "root", "mariadb");
      //Class.forName("org.mysql.jdbc.Driver");
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }
  }

  /**
   * closes the database connection
   */
  public void closeDB ()
  {
    try
    {
      dbConn.close ();
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }
  }

  /**
   * get a format ID
   *
   * @param theFormat - the forat to get ID of
   * @return the format's ID
   */
  public int getFormatID (MatchFormat theFormat)
  {
    int ID = 0;
    try
    {
      String sql = "SELECT FormatID FROM `MatchFormat` WHERE MatchType = ?";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setString (1, theFormat.getmFormatName ());
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        ID = resultSet.getInt ("FormatID");
      }

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot retrieve FormatID");
    }

    return ID;
  }

  /**
   * insert a format to the database
   *
   * @param theFormat - the format to insert
   * @return the format's ID
   */
  public int insertFormat (MatchFormat theFormat)
  {
    int ID = 0;
    try
    {
      String sql = "CALL InsertFormat(?,?,?,?,?,?,?,?,?,?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setString (1, theFormat.getmFormatName ());
      statement.setString (2, theFormat.getmDescription ());
      statement.setInt (3, theFormat.getmNumSets ());
      statement.setBoolean (4, theFormat.getMbAdvantage ());
      statement.setInt (5, theFormat.getmGamesInSet ());
      statement.setInt (6, theFormat.getmTibreakTo ());
      statement.setString (7, theFormat.getmCode ());
      //The two is total players in the format.
      //I refuse to develop for 4 players per match
      statement.setInt (8, 2);
      //Threshold is ambiguous and never used so I ignore it
      statement.setInt (9, 1);
      //has decider is ambiguous and never used so I ignore it
      statement.setBoolean (10, false);
      //has decider is ambiguous and never used so I ignore it
      statement.setInt (11, 0);
      statement.setBoolean (12, theFormat.getMbSuperTiebreak ());
      statement.executeQuery ();
    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert format");
      throw new RuntimeException (e);
    }

    ID = getFormatID (theFormat);

    return ID;
  }

  /**
   * get a player ID
   *
   * @param PlayerName - name of the player who's id is needed
   * @return the Player's ID
   */
  public int getPlayerID (String PlayerName)
  {
    int ID = 0;
    try
    {
      String sql = "SELECT PlayerID FROM Player WHERE Name = ?";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setString (1, PlayerName);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        ID = resultSet.getInt ("PlayerID");
      }

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot retrieve playerID");
    }
    return ID;
  }

  /**
   * get a player team
   *
   * @param playerID - id of the player who's team is needed
   * @return the Player's team
   */
  public String getPlayerTeam (int playerID)
  {
    String info = "no data returned";
    try
    {
      String sql = "SELECT Team.Name FROM Player, Team WHERE PlayerID = ? "
          + "AND Player.TeamID = Team.TeamID LIMIT 1";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        info = resultSet.getString ("Name");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return info;
  }

  /**
   * get a player hand
   *
   * @param playerID - id of the player who's team is needed
   * @return the Player's handedness
   */
  public String getPlayerHandedness (int playerID)
  {
    String info = "no data returned";
    try
    {
      String sql =
          "SELECT Handedness.Name FROM Player, Handedness WHERE PlayerID = ? "
              + "AND Player.HandednessID = Handedness.HandednessID LIMIT 1";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        info = resultSet.getString ("Name");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return info;
  }

  /**
   * get a player year
   *
   * @param playerID - id of the player who's year is needed
   * @return the Player's year
   */
  public int getPlayerYear (int playerID)
  {
    int info = 0;
    try
    {
      String sql = "SELECT Year FROM Player WHERE PlayerID = ? LIMIT 1";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        info = resultSet.getInt ("Year");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return info;
  }

  /**
   * insert a Player to the database
   *
   * @param thePlayer - Player to insert
   * @return the player's ID
   */
  public int insertPlayer (Player thePlayer)
  {
    int ID = 0;
    String Null = null;
    try
    {
      String sql = "CALL InsertPLayer (?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setString (1, thePlayer.getmName ());
      statement.executeQuery ();

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert player");
      throw new RuntimeException (e);
    }

    ID = getPlayerID (thePlayer.getmName ());

    try
    {
      String sql = "CALL UpdatePlayerMisc2 (?,?,?,?,?,?,?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, ID);
      statement.setString (2, thePlayer.getmRank ());
      statement.setString (3, thePlayer.getmTeam ());
      //this is to enter entry and we dont use that
      statement.setString (4, Null);
      statement.setString (5, thePlayer.getmHandedness ());
      statement.setString (6, thePlayer.getmIOC ());
      //both of the following values have to do with tourney stuff
      //we dont do tourney stuff here
      statement.setInt (7, 0);
      statement.setInt (8, 0);
      statement.setInt (9, thePlayer.getmYear ());
      statement.executeQuery ();

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot update player");
      throw new RuntimeException (e);
    }

    return ID;
  }

  /**
   * get a matchID
   *
   * @param theMatch - the match to retrieve the ID of
   * @return the match's ID
   */
  public int getMatchID (Match theMatch)
  {
    int ID = 0;

    try
    {
      String sql = "SELECT MatchID FROM TennisMatch WHERE MUID = ?";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, theMatch.getmMUID ());
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        ID = resultSet.getInt ("MatchID");
      }

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot retrieve matchID");
    }
    return ID;
  }

  /**
   * insert a Match to the database
   *
   * @param theMatch - Match to insert
   * @return the match's ID
   */
  public int insertMatch (Match theMatch)
  {
    int ID = 0;
    insertFormat (theMatch.getmMatchFormat ());
    int formatID = getFormatID (theMatch.getmMatchFormat ());
    int playerOneID = insertPlayer (theMatch.getmParticipants ().get (0));
    int playerTwoID = insertPlayer (theMatch.getmParticipants ().get (1));
    int winnerID = getPlayerID (theMatch.getmMatchWinner ().getmName ());

    try
    {
      String sql = "CALL InsertMatch (?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, theMatch.getmMUID ());
      statement.setDate (2, theMatch.getmDate ());
      statement.setInt (3, formatID);
      statement.executeQuery ();

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert match");
      throw new RuntimeException (e);
    }

    ID = getMatchID (theMatch);

    try
    {
      String sql = "CALL InsertMatchData (?,?,?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, ID);
      statement.setInt (2, theMatch.getmPOneFinalScore ());
      statement.setInt (3, theMatch.getmPTwoFinalScore ());
      statement.setInt (4, winnerID);
      statement.setString (5, String.valueOf (theMatch.getmScoreboard ()));
      statement.executeQuery ();

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert match data");
      throw new RuntimeException (e);
    }

    try
    {
      int count = 0;
      for (Player temp : theMatch.getmParticipants ())
      {
        int playerID = getPlayerID (temp.getmName ());
        String sql = "CALL InsertMatchPlayer (?,?,?)";
        PreparedStatement statement = dbConn.prepareStatement (sql);
        statement.setInt (1, ID);
        statement.setInt (2, playerID);
        statement.setInt (3, count);
        statement.executeQuery ();
        count++;
      }

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert player to match");
      throw new RuntimeException (e);
    }
    for (Set temp : theMatch.getmSets ())
    {
      insertSet (temp, theMatch);
    }

    return ID;
  }

  /**
   * get a setID
   *
   * @param theSet   - the set to retrieve the ID of
   * @param theMatch - the match the set is in
   * @return the set's ID
   */
  public int getSetID (Set theSet, Match theMatch)
  {
    int ID = 0;
    int matchID = getMatchID (theMatch);

    try
    {
      String sql = "SELECT SetID FROM TennisSet WHERE SetNumInMatch = ?"
          + " AND MatchID = ?";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (2, matchID);
      statement.setInt (1, theSet.getmSetNumInMatch ());
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        ID = resultSet.getInt ("SetID");
      }

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot retrieve SetID");
      throw new RuntimeException (e);
    }
    return ID;
  }

  /**
   * insert a set to the database
   *
   * @param theSet   - the set to enter
   * @param theMatch - the match the set is from
   * @return the id of the set
   */
  public int insertSet (Set theSet, Match theMatch)
  {
    int ID = 0;
    int matchID = getMatchID (theMatch);

    try
    {
      String sql = "CALL InsertSet (?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, matchID);
      statement.setInt (2, theSet.getmSetNumInMatch ());
      statement.executeQuery ();
    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "Error inserting set");
      throw new RuntimeException (e);
    }

    ID = getSetID (theSet, theMatch);

    for (Game temp : theSet.getmGames ())
    {
      insertGame (temp, theSet, theMatch);
    }

    return ID;
  }

  /**
   * get a gameID
   *
   * @param theGame  - the game to retrieve the ID of
   * @param theSet   - the set the game is in
   * @param theMatch - the match the game is in
   * @return the game's ID
   */
  public int getGameID (Game theGame, Set theSet, Match theMatch)
  {
    int ID = 0;
    int matchID = getMatchID (theMatch);
    int setID = getSetID (theSet, theMatch);

    try
    {
      String sql = "SELECT GameID " + "FROM TennisGame, TennisSet "
          + "WHERE TennisGame.SetID = TennisSet.SetID "
          + "AND TennisSet.MatchID = ? " + "AND GameInSetNum = ? "
          + "AND TennisGame.SetID = ?";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, matchID);
      statement.setInt (2, theGame.getmGameInSetNum ());
      statement.setInt (3, setID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        ID = resultSet.getInt ("GameID");
      }

    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot retrieve gameID");
    }
    return ID;
  }

  /**
   * insert a game to the database
   *
   * @param theGame  - the game to enter
   * @param theSet   - the set the game is from
   * @param theMatch - the match the game is from
   * @return the id of the game
   */
  public int insertGame (Game theGame, Set theSet, Match theMatch)
  {
    int ID = 0;
    int serverID = getPlayerID (theGame.getmServer ().getmName ());
    int setID = getSetID (theSet, theMatch);

    try
    {
      String sql = "CALL InsertGame (?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, setID);
      statement.setInt (2, serverID);
      statement.setInt (3, theGame.getmGameInSetNum ());
      statement.executeQuery ();
    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "Error inserting game");
      throw new RuntimeException (e);
    }

    ID = getGameID (theGame, theSet, theMatch);

    for (Point temp : theGame.getmPoints ())
    {
      insertPoint (temp, temp.getmPointWinner (), ID);
    }

    return ID;
  }

  /**
   * insert a point to the database
   *
   * @param thePoint - the point to enter
   * @param winner   - the winner of the point
   * @param GameID   - the Game the point is in
   */
  public void insertPoint (Point thePoint, Player winner, int GameID)
  {
    int WinnerID = getPlayerID (winner.getmName ());
    try
    {
      String sql = "CALL InsertPoint (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, thePoint.getmPOneGameScore ());
      statement.setInt (2, thePoint.getmPTwoGameScore ());
      statement.setInt (3, thePoint.getmPointNumber ());
      statement.setInt (4, thePoint.getmPointIndex ());
      statement.setDate (5, thePoint.getmUts ());
      statement.setInt (6, WinnerID);
      statement.setInt (7, GameID);
      statement.setString (8, String.valueOf (thePoint.getmTennisCode ()));
      statement.setString (9, String.valueOf (thePoint.getmResult ()));
      statement.setString (10, thePoint.getmStroke ());
      statement.setString (11, thePoint.getmFirstServe ());
      statement.setString (12, thePoint.getmServeError ());
      statement.setString (13, String.valueOf (thePoint.getmHand ()));
      statement.setBoolean (14, thePoint.getmBreakPoint ());
      statement.setBoolean (15, thePoint.getmDeuce ());
      statement.executeQuery ();
    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert point");
      throw new RuntimeException (e);
    }

  }

  /**
   * gets a player's name from the database
   *
   * @param PlayerID - the player's ID
   */
  public String getPlayerName (int PlayerID)
  {
    String info = "no data returned";
    try
    {
      String sql = "SELECT Name FROM Player WHERE PlayerID = ? LIMIT 1";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, PlayerID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        info = resultSet.getString ("name");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return info;
  }

  /**
   * gets a players most recent matches from the database
   *
   * @param PlayerName - the player's Name
   * @param numMatches - the number of matches to grab
   * @return an arraylist of match ids
   */
  public ArrayList<Integer> getPlayerMatches (String PlayerName, int numMatches)
  {
    ArrayList<Integer> matchList = new ArrayList<> ();
    int startIndex = 0;
    try
    {
      String sql = "CALL searchPlayerOne (?, ?, ?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setString (1, PlayerName);
      statement.setInt (2, startIndex);
      statement.setInt (3, numMatches);
      ResultSet resultSet = statement.executeQuery ();
      while (resultSet.next ())
      {
        matchList.add (resultSet.getInt ("TennisMatch.MatchID"));
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "CALL relSearchPlayerTwo (?, ?, ?)";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setString (1, PlayerName);
      statement.setInt (2, startIndex);
      statement.setInt (3, numMatches);
      ResultSet resultSet = statement.executeQuery ();
      while (resultSet.next ())
      {
        matchList.add (resultSet.getInt ("TennisMatch.MatchID"));
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return matchList;
  }

  /**
   * gets a players first serve percentage
   *
   * @param matchID  - the id of the match to pull stats for
   * @param playerID - ID of player to get stats for
   * @return the first serve percent for a player in one match
   */
  public double getServePercentMatch (int matchID, int playerID)
  {
    ArrayList<Integer> matchStats = new ArrayList<> ();
    double servePercent = -1.0;
    double failedServe;
    double totalServe;
    try
    {
      String sql = "Select pointsServeFailMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        matchStats.add (resultSet.getInt ("t"));
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "Select pointsServedMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        matchStats.add (resultSet.getInt ("t"));
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    failedServe = matchStats.get (0);
    totalServe = matchStats.get (1);

    if (totalServe != 0)
    {
      servePercent = 1 - (failedServe / totalServe);
    }
    else
    {
      servePercent = 1 - (failedServe / (totalServe + 1));
    }

    return servePercent;
  }

  /**
   * gets a players with lead percentage
   *
   * @param matchID  - the id of the match to pull stats for
   * @param playerID - ID of player to get stats for
   * @return the percent of points won while in the lead
   */
  public double getLeadPercentMatch (int matchID, int playerID)
  {
    double leadPercent = -1.0;
    double leadWon = 0;
    double leadTotal = 0;
    try
    {
      String sql = "Select withLeadWonMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        leadWon = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "Select withLeadTotalMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        leadTotal = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    if (leadTotal != 0)
    {
      leadPercent = (leadWon / leadTotal);
    }
    else
    {
      leadPercent = (leadWon / (leadTotal + 1));
    }

    return leadPercent;
  }

  /**
   * gets a players with tight percentage
   *
   * @param matchID  - the id of the match to pull stats for
   * @param playerID - ID of player to get stats for
   * @return the percent of points won while in the tight
   */
  public double getTightPercentMatch (int matchID, int playerID)
  {
    double tightPercent = -1.0;
    double tightWon = 0;
    double tightTotal = 0;
    try
    {
      String sql = "Select withTightWonMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        tightWon = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "Select withTightTotalMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        tightTotal = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    if (tightTotal != 0)
    {
      tightPercent = (tightWon / tightTotal);
    }
    else
    {
      tightPercent = (tightWon / (tightTotal + 1));
    }

    return tightPercent;
  }

  /**
   * gets a players with Behind percentage
   *
   * @param matchID  - the id of the match to pull stats for
   * @param playerID - ID of player to get stats for
   * @return the percent of points won while behind
   */
  public double getBehindPercentMatch (int matchID, int playerID)
  {
    double behindPercent = -1.0;
    double behindWon = 0;
    double behindTotal = 0;
    try
    {
      String sql = "Select withBehindWonMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        behindWon = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "Select withBehindTotalMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        behindTotal = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    if (behindTotal != 0)
    {
      behindPercent = (behindWon / behindTotal);
    }
    else
    {
      behindPercent = (behindWon / (behindTotal + 1));
    }

    return behindPercent;
  }

  /**
   * gets a players with breakpoint percentage
   *
   * @param matchID  - the id of the match to pull stats for
   * @param playerID - ID of player to get stats for
   * @return the percent of breakpoint points won
   */
  public double getBreakpointPercentMatch (int matchID, int playerID)
  {
    double breakpointPercent = -1.0;
    double breakpointWon = 0;
    double breakpointTotal = 0;
    try
    {
      String sql = "select breakPointsServedWonMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        breakpointWon = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "Select breakPointsServedMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        breakpointTotal = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    if (breakpointTotal != 0)
    {
      breakpointPercent = (breakpointWon / breakpointTotal);
    }
    else
    {
      breakpointPercent = (breakpointWon / (breakpointTotal + 1));
    }

    return breakpointPercent;
  }

  /**
   * gets a players with deucepoint percentage
   *
   * @param matchID  - the id of the match to pull stats for
   * @param playerID - ID of player to get stats for
   * @return the percent of deuce points won
   */
  public double getDeucePercentMatch (int matchID, int playerID)
  {
    double deucePercent = -1.0;
    double deuceWon = 0;
    double deuceTotal = 0;
    try
    {
      String sql = "Select deucePointsMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        deuceTotal = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    try
    {
      String sql = "select deucePointsWonMatch (?, ?) as t";
      PreparedStatement statement = dbConn.prepareStatement (sql);
      statement.setInt (1, playerID);
      statement.setInt (2, matchID);
      ResultSet resultSet = statement.executeQuery ();
      if (resultSet.next ())
      {
        deuceWon = resultSet.getInt ("t");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    //handle division by 0
    if (deuceTotal != 0)
    {
      deucePercent = (deuceWon / deuceTotal);
    }
    else
    {
      deucePercent = (deuceWon / (deuceTotal + 1));
    }

    return deucePercent;
  }

}
