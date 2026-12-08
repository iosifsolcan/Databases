package org.example.DatabaseQueryService;

import org.example.Accommodation.Accommodation;
import org.example.AccommodationInsert.AccommodationInsert;
import org.example.RetrieveAccommodationData.RetrieveAccommodationData;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class DatabaseQueryService {

  private final AccommodationInsert insert;
  private final RetrieveAccommodationData retrieveAccommodationData;

  public DatabaseQueryService(Connection connection) {
    this.insert = new AccommodationInsert(connection);
    this.retrieveAccommodationData = new RetrieveAccommodationData(connection);
  }

  public void insertData() throws SQLException {
    insert.insertData();
  }

  public List<Accommodation> retrieveAccommodationInfo() throws SQLException {
    return retrieveAccommodationData.retrieveAccommodationData();
  }
}