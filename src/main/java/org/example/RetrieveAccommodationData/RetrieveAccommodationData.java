package org.example.RetrieveAccommodationData;

import org.example.Accommodation.Accommodation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RetrieveAccommodationData {

  private final Connection connection;

  public RetrieveAccommodationData(Connection connection) {
    this.connection = connection;
  }

  public List<Accommodation> retrieveAccommodationData() throws SQLException {

    String sql =
        "SELECT * FROM accommodation a "
            + "JOIN accommodation_room_fair_relation r ON a.id = r.accommodation_id "
            + "JOIN room_fair rf ON r.room_fair_id = rf.id";

    List<Accommodation> accommodations = new ArrayList<>();

    try (PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery()) {

      while (resultSet.next()) {

        Accommodation accommodation = new Accommodation();

        accommodation.setId(resultSet.getInt("id"));
        accommodation.setType(resultSet.getString("type"));
        accommodation.setBedType(resultSet.getString("bedType"));
        accommodation.setMaxGuests(resultSet.getInt("maxGuests"));
        accommodation.setDescription(resultSet.getString("description"));
        accommodation.setValue(resultSet.getDouble("value"));
        accommodation.setSeason(resultSet.getString("season"));

        accommodations.add(accommodation);
      }
      return accommodations;
    }
  }
}
