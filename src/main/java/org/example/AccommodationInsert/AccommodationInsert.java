package org.example.AccommodationInsert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccommodationInsert {
  private final Connection connection;

  public AccommodationInsert(Connection connection) {
    this.connection = connection;
  }

  public void insertData() {

    try {
      String sql1 =
          "INSERT INTO accommodation (id, type, bedType, maxGuests, description) VALUES (?, ?, ?, ?, ?)";

      try (PreparedStatement preparedStatement1 = connection.prepareStatement(sql1)) {
        preparedStatement1.setInt(1, 1);
        preparedStatement1.setString(2, "Apartment");
        preparedStatement1.setString(3, "Double");
        preparedStatement1.setInt(4, 4);
        preparedStatement1.setString(5, "Modern apartment");
        preparedStatement1.executeUpdate();

        preparedStatement1.setInt(1, 2);
        preparedStatement1.setString(2, "Hotel");
        preparedStatement1.setString(3, "Queen");
        preparedStatement1.setInt(4, 2);
        preparedStatement1.setString(5, "Comfortable double room with a queen-size bed");
        preparedStatement1.executeUpdate();
      }

      String sql2 = "INSERT INTO room_fair (id, value, season) VALUES (?, ?, ?)";
      try (PreparedStatement preparedStatement2 = connection.prepareStatement(sql2)) {

        preparedStatement2.setInt(1, 1);
        preparedStatement2.setDouble(2, 245.75);
        preparedStatement2.setString(3, "Summer");
        preparedStatement2.executeUpdate();

        preparedStatement2.setInt(1, 2);
        preparedStatement2.setDouble(2, 203.99);
        preparedStatement2.setString(3, "Winter");
        preparedStatement2.executeUpdate();

        preparedStatement2.setInt(1, 3);
        preparedStatement2.setDouble(2, 489.99);
        preparedStatement2.setString(3, "Summer");
        preparedStatement2.executeUpdate();

        preparedStatement2.setInt(1, 4);
        preparedStatement2.setDouble(2, 289.99);
        preparedStatement2.setString(3, "Winter");
        preparedStatement2.executeUpdate();
      }

      String sql3 =
          "INSERT INTO accommodation_room_fair_relation (id, accommodation_id, room_fair_id) VALUES (?, ?, ?)";

      try (PreparedStatement preparedStatement3 = connection.prepareStatement(sql3)) {

        preparedStatement3.setInt(1, 1);
        preparedStatement3.setInt(2, 1);
        preparedStatement3.setInt(3, 1);
        preparedStatement3.executeUpdate();

        preparedStatement3.setInt(1, 2);
        preparedStatement3.setInt(2, 1);
        preparedStatement3.setInt(3, 2);
        preparedStatement3.executeUpdate();

        preparedStatement3.setInt(1, 3);
        preparedStatement3.setInt(2, 2);
        preparedStatement3.setInt(3, 3);
        preparedStatement3.executeUpdate();

        preparedStatement3.setInt(1, 4);
        preparedStatement3.setInt(2, 2);
        preparedStatement3.setInt(3, 4);
        preparedStatement3.executeUpdate();
      }

    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
  }
}
