package edu.pacificu.cs.cs325.tennisapp;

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
   *
   */
  public TennisDBDAO (){

  }

  /**
   * opens the database connection
   *
   */
  //add open and close functions
  public void openDB () {
    try
    {
      dbConn = DriverManager.getConnection("jdbc:mysql://10.0.2.2:3306/TennisDB","root","mariadb");
      //Class.forName("org.mysql.jdbc.Driver");
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }
  }

  /**
   * closes the database connection
   *
   */
  public void closeDB () {
    try
    {
      dbConn.close ();
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }
  }

  public void insertPoint (Point thePoint, int WinnerID, int GameID) {
    try {
      String sql = "CALL InsertPoint (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement(sql);
      statement.setInt(1, thePoint.getmPOneGameScore ());
      statement.setInt(2, thePoint.getmPTwoGameScore ());
      statement.setInt(3, thePoint.getmPointNumber ());
      statement.setInt(4, thePoint.getmPointIndex ());
      statement.setDate(5, thePoint.getmUts ());
      statement.setInt(6, WinnerID);
      statement.setInt(7,GameID);
      statement.setString(8,String.valueOf
          (thePoint.getmTennisCode ()));
      statement.setString(9,String.valueOf (thePoint.getmResult ()));
      statement.setString(10, thePoint.getmStroke ());
      statement.setString (11, thePoint.getmFirstServe ());
      statement.setString (12, thePoint.getmServeError ());
      statement.setString (13, String.valueOf
          (thePoint.getmHand ()));
      statement.setBoolean (14, thePoint.getmBreakPoint ());
      statement.setBoolean (15, thePoint.getmDeuce ());
      statement.executeQuery();
    }
    catch (SQLException e)
    {
      Log.d (LOG_TAG, "cannot insert point");
    }

  }

  public int getPlayerID (String PlayerName) {
    int ID = 0;
    try {
      String sql = "SELECT PlayerID FROM Player WHERE Player.Name = ?";
      PreparedStatement statement = dbConn.prepareStatement(sql);
      statement.setString(1, PlayerName);
      ResultSet resultSet = statement.executeQuery();
      if (resultSet.next()) {
        ID = resultSet.getInt("PlayerID");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }
    return ID;
  }

  public void insertGame (Game theGame, int setID) {
    int gameID;
    int serverID = getPlayerID (theGame.getmServer ().getmName ());
    try {
      String sql = "CALL InsertGame (?,?,?)";
      PreparedStatement statement = dbConn.prepareStatement(sql);
      statement.setInt(1, setID);
      statement.setInt(2, serverID);
      statement.setInt(3, theGame.getmGameInSetNum ());
      ResultSet resultSet = statement.executeQuery();
      if (resultSet.next()) {
        gameID = resultSet.getInt ("GameID");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }
  }

  /**
   * gets a player's name from the database
   *
   */
  public String getPlayerName (int PlayerID) {
    String info = "no data returned";
    try {
      String sql = "SELECT Name FROM Player WHERE PlayerID = ? LIMIT 1";
      PreparedStatement statement = dbConn.prepareStatement(sql);
      statement.setInt(1, PlayerID);
      ResultSet resultSet = statement.executeQuery();
      if (resultSet.next()) {
        info = resultSet.getString("name");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return info;
  }



  public String getPlayerMatches (String playerName) {
    String info = "no data returned";
    try {
      String sql = "SELECT Name FROM Player WHERE PlayerID = ? LIMIT 1";
      PreparedStatement statement = dbConn.prepareStatement(sql);
      statement.setString(1, playerName);
      ResultSet resultSet = statement.executeQuery();
      if (resultSet.next()) {
        info = resultSet.getString("name");
      }
    }
    catch (SQLException e)
    {
      throw new RuntimeException (e);
    }

    return info;
  }

}
