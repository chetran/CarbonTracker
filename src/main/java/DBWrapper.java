import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class DBWrapper {

    // Database connection parameters
    private static final String URL = "jdbc:postgresql://localhost:5432/";
    private static final String USER = "postgres";
    private static final String PASSWORD = "hejsan";

    public static void main(String[] args) {
        // Step 1: Load the PostgreSQL JDBC driver (optional for modern JDBC versions)
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found. Include it in your library path.");
            e.printStackTrace();
            return;
        }

        // Step 2: Establish a connection to the database
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            if (connection != null) {
                System.out.println("Connected to the PostgreSQL server successfully.");

                // Step 3: Create a statement and execute a query to get all cars
                Statement statement = connection.createStatement();
                String query = "SELECT make, model, year, id FROM Cars";

                ResultSet resultSet = statement.executeQuery(query);

                // Step 4: Process the result set and print all car details
                System.out.println("Cars in the database:");
                while (resultSet.next()) {
                    String make = resultSet.getString("make");
                    String model = resultSet.getString("model");
                    String year = resultSet.getString("year");
                    String id = resultSet.getString("id");

                    System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year + ", ID: " + id);
                }

                // Close the result set and statement
                resultSet.close();
                statement.close();
            } else {
                System.out.println("Failed to make connection!");
            }
        } catch (SQLException e) {
            System.out.println("PostgreSQL connection failure.");
            e.printStackTrace();
        }
    }
}
