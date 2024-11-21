package edu.pacificu.cs.cs325.tennisapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TennisDBDAO
{
  private Connection dbConn;

  public TennisDBDAO (){
  }

  //add open and close functions
  public void openDB () {
    try
    {
      dbConn = DriverManager.getConnection("jdbc:mariadb://10.0.2.2:3306/TennisDB","root","mariadb");
      Class.forName("org.mariadb.jdbc.Driver");
    }
    catch (SQLException | ClassNotFoundException e)
    {
      throw new RuntimeException (e);
    }
  }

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
}
