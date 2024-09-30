package ApiManager;

import POJO.CarbonInfo;

import java.sql.*;
import java.util.HashSet;
import java.util.Set;

public class DBWrapper {

    // Database connection parameters
    private static final String URL = "jdbc:postgresql://localhost:5432/";
    private static final String USER = "postgres";
    private static final String PASSWORD = "hejsan";
    private Connection conn;
    private Set<String> makes;
    public DBWrapper() {
        try {
            this.conn = DriverManager.getConnection(URL, USER, PASSWORD);
            generateMakes();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        DBWrapper db = new DBWrapper();
        System.out.println(db.getYears("Volvo", "V90"));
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

    private void generateMakes() {
        String query = "SELECT DISTINCT make FROM Cars";
        this.makes = new HashSet<>();

        try (Statement statement = conn.createStatement()) {
            ResultSet res = statement.executeQuery(query);
            while (res.next()) {
                makes.add(res.getString("make"));  // Add the make to the set
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Set<String> getModels(String make) {
        String query = "SELECT model FROM Cars WHERE make = ?";
        Set<String> models = new HashSet<>();

        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, make);
            ResultSet res = preparedStatement.executeQuery();
            while (res.next()) {
                models.add(res.getString("model"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return models;
    }
    public Set<String> getYears(String make, String model) {
        String query = "SELECT year FROM Cars WHERE make = ? AND model = ?";
        Set<String> years = new HashSet<>();

        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, make);
            preparedStatement.setString(2, model);
            ResultSet res = preparedStatement.executeQuery();
            while (res.next()) {
                years.add(res.getString("year"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return years;
    }

    public String getID(String make, String model, String year) {
        String query = "SELECT id FROM Cars WHERE make = ? AND model = ? AND year = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, make);
            preparedStatement.setString(2, model);
            preparedStatement.setString(3, year);
            ResultSet res = preparedStatement.executeQuery();
            if (res.next()) {
                return res.getString("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public Set<String> getMakes() {
        return this.makes;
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
