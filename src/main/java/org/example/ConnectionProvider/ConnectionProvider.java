package org.example.ConnectionProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionProvider {

  public Connection getConnection() {
    String url = "jdbc:postgresql://localhost:5432/booking_database";
    Properties props = new Properties();
    props.setProperty("user", "postgres");
    props.setProperty("password", "mysecretpassword");
    props.setProperty("ssl", "false");
    try {
      return DriverManager.getConnection(url, props);

    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }
}
