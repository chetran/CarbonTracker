package ApiManager;

import POJO.CarbonInfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Set;

public class DBWrapper {

    // Database connection parameters
    private static final String URL = "jdbc:postgresql://localhost:5432/mydatabase";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";
    private Connection conn;
    private Set<String> makes;
    public DBWrapper() {
        try {
            this.conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        DBWrapper db = new DBWrapper();
    }
    public Connection connection() {
        return conn;
    }
    public int addCar(String make, String model, String year, String id) {
        String insertCarSQL = "INSERT INTO Cars (make, model, year, id) VALUES (?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = conn.prepareStatement(insertCarSQL)) {
            // Set the values for each placeholder in the SQL query
            preparedStatement.setString(1, make);
            preparedStatement.setString(2, model);
            preparedStatement.setString(3, year);
            preparedStatement.setString(4, id);

            // Execute the insert statement
            int rowsInserted = preparedStatement.executeUpdate();
            return rowsInserted;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static void loadVehicles() {
        // Initialze
        DBWrapper db = new DBWrapper();
        CarbonHTTP http = new CarbonHTTP(CarbonFileManager.getApi());

        // Load database with vehicles
        CarbonInfo[] vehicleMakes = CTJsonConverter.getList(http.GETRequest("vehicle_makes"));
        for (CarbonInfo make : vehicleMakes) {
            CarbonInfo[] modelList  = CTJsonConverter.getList(http.GETRequest("vehicle_makes/" + make.data.id + "/vehicle_models"));
            for (CarbonInfo model: modelList) {
                db.addCar(model.data.attributes.vehicle_make, model.data.attributes.name, String.valueOf(model.data.attributes.year), model.data.id);
            }
        }
    }
}
