import org.example.Accommodation.Accommodation;
import org.example.ConnectionProvider.ConnectionProvider;
import org.example.DatabaseQueryService.DatabaseQueryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestingPrintPrices {

  @BeforeEach
  public void cleanDatabase() throws SQLException {
    ConnectionProvider database = new ConnectionProvider();

    try (Connection connection = database.getConnection();
        Statement statement = connection.createStatement()) {

      statement.executeUpdate("DELETE FROM accommodation_room_fair_relation");
      statement.executeUpdate("DELETE FROM room_fair");
      statement.executeUpdate("DELETE FROM accommodation");
    }
  }

  @Test
  public void testPrintPrices() throws SQLException {
    ConnectionProvider database = new ConnectionProvider();
    try (Connection connection = database.getConnection()) {

      DatabaseQueryService service = new DatabaseQueryService(connection);

      service.insertData();

      List<Accommodation> accommodations = service.retrieveAccommodationInfo();

      assertEquals(4, accommodations.size());

      assertEquals("Apartment", accommodations.get(0).getType());
      assertEquals(245.75, accommodations.get(0).getValue());
      assertEquals("Summer", accommodations.get(0).getSeason());

      assertEquals("Apartment", accommodations.get(1).getType());
      assertEquals(203.99, accommodations.get(1).getValue());
      assertEquals("Winter", accommodations.get(1).getSeason());

      assertEquals("Hotel", accommodations.get(2).getType());
      assertEquals(489.99, accommodations.get(2).getValue());
      assertEquals("Summer", accommodations.get(2).getSeason());

      assertEquals("Hotel", accommodations.get(3).getType());
      assertEquals(289.99, accommodations.get(3).getValue());
      assertEquals("Winter", accommodations.get(3).getSeason());
    }
  }
}
