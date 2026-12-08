package org.example.Run;

import org.example.ConnectionProvider.ConnectionProvider;
import org.example.Accommodation.Accommodation;
import org.example.DatabaseQueryService.DatabaseQueryService;
import org.example.PrintPrices.PrintPrices;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Run {

  public void runApp() {

    ConnectionProvider connectionProvider = new ConnectionProvider();

    try (Connection connection = connectionProvider.getConnection()) {

      DatabaseQueryService databaseQueryService =
              new DatabaseQueryService(connection);

      databaseQueryService.insertData();

      List<Accommodation> accommodationList =
              databaseQueryService.retrieveAccommodationInfo();

      PrintPrices printPrices = new PrintPrices();
      printPrices.printPrices(accommodationList);
    }
    catch (SQLException e)
    {
      System.out.println(e.getMessage());
    }
  }
}