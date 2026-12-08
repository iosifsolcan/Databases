import org.example.ConnectionProvider.ConnectionProvider;
import org.example.DatabaseQueryService.DatabaseQueryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestingInsertData {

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
  public void testInsertData() throws SQLException {

    ConnectionProvider database = new ConnectionProvider();

    try (Connection connection = database.getConnection()) {

      DatabaseQueryService service = new DatabaseQueryService(connection);

      service.insertData();

      String sql1 = "SELECT COUNT(*) FROM accommodation";

      try (PreparedStatement preparedStatement = connection.prepareStatement(sql1);
          ResultSet resultSet1 = preparedStatement.executeQuery()) {

        resultSet1.next();
        assertEquals(2, resultSet1.getInt(1));
      }

      String sql2 = "SELECT COUNT(*) FROM room_fair";

      try (PreparedStatement preparedStatement = connection.prepareStatement(sql2);
          ResultSet resultSet2 = preparedStatement.executeQuery()) {

        resultSet2.next();
        assertEquals(4, resultSet2.getInt(1));
      }

      String sql3 = "SELECT COUNT(*) FROM accommodation_room_fair_relation";

      try (PreparedStatement preparedStatement = connection.prepareStatement(sql3);
          ResultSet resultSet3 = preparedStatement.executeQuery()) {

        resultSet3.next();
        assertEquals(4, resultSet3.getInt(1));
      }
    }
  }
}
