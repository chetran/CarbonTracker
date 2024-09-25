package Models;

import org.json.JSONArray;
import org.json.JSONObject;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import ApiManager.CarbonWrapper;
import ApiManager.DatabaseWrapper;

import java.util.Set;

/*
  *** (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)
 */
public class CTModel {

    private CarbonWrapper carbonWrapper;
    private DatabaseWrapper databaseWrapper;
    private String carMake, carModel, carYear;
    private int distance;
    private final String user = "Alice";

    // Constructor initializing CarbonWrapper and DatabaseWrapper
    public CTModel(CarbonWrapper carbonWrapper) {
        carbonWrapper = this.carbonWrapper;

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new IllegalStateException("Database environment variables are not set.");
        }

        databaseWrapper = new DatabaseWrapper(url, user, password);
        databaseWrapper.connect();
    }

    //Legacy constructor for VechiledDataInserter
    public CTModel(String apiKey) {
        this.carbonWrapper = new CarbonWrapper(apiKey);
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new IllegalStateException("Database environment variables are not set.");
        }

        databaseWrapper = new DatabaseWrapper(url, user, password);
        databaseWrapper.connect();
    }

    // Fetch all car makes from the database instead of the API
    public Set<String> getAllMakes() {
        Set<String> carMakes = new HashSet<>();
        Connection connection = databaseWrapper.connect();

        if (connection != null) {
            try {
                String query = "SELECT make FROM CarMakes";
                PreparedStatement stmt = connection.prepareStatement(query);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    carMakes.add(rs.getString("make"));
                }

                stmt.close();
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to connect to the database.");
        }
        return carMakes;
    }

    // Fetch models for a specific car make from the database
    public Set<String> getModelsFromMake() {
        Set<String> carModels = new HashSet<>();
        Connection connection = databaseWrapper.connect();

        if (connection != null) {
            try {
                String query = "SELECT model FROM CarModels WHERE make = ?";
                PreparedStatement stmt = connection.prepareStatement(query);
                stmt.setString(1, this.carMake);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    carModels.add(rs.getString("model"));
                }

                stmt.close();
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to connect to the database.");
        }
        return carModels;
    }

    // Fetch years for a specific car model from the database
    public Set<String> getYearsFromModel() {
        Set<String> carYears = new HashSet<>();
        Connection connection = databaseWrapper.connect();

        if (connection != null) {
            try {
                String query = "SELECT year FROM CarModels WHERE make = ? AND model = ?";
                PreparedStatement stmt = connection.prepareStatement(query);
                stmt.setString(1, this.carMake);
                stmt.setString(2, this.carModel);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    carYears.add(rs.getString("year"));
                }

                stmt.close();
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to connect to the database.");
        }
        return carYears;
    }

    // Setters for car details
    public void setMake(String carMake) {
        this.carMake = carMake;
    }

    public void setModel(String carModel) {
        this.carModel = carModel;
    }

    public void setCarYear(String carYear) {
        this.carYear = carYear;
    }
    
    public void setDistance(Integer distance)
    {
        this.distance = distance;
    }
    
    public int getCarCarbonEmission()
    {

        Connection connection = databaseWrapper.connect();
        String vehicleId = "";

        if (connection != null) {
            try {
                String query = "SELECT id FROM CarModels WHERE make = ? AND model = ? AND year = ?";
                PreparedStatement stmt = connection.prepareStatement(query);
                stmt.setString(1, this.carMake);
                stmt.setString(2, this.carModel);
                stmt.setInt(3, Integer.parseInt(this.carYear));
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    vehicleId = (rs.getString("id"));
                }

                stmt.close();
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to connect to the database.");
        }

        return Integer.parseInt(vehicleId);
    }

    public JSONArray EmissionResponse()
    {
        JSONObject a = new JSONObject();
        a.put("username",this.user);
        a.put("emission",getCarCarbonEmission());
        a.put("make",this.carMake);
        a.put("model",this.carModel);
        a.put("year",this.carYear);
        a.put("dateOfRegistration", LocalDateTime.now());
        a.put("Distance",this.distance);
        return new JSONArray(a);
    }
    public void registerEmission()
    {
        try {
            // Get database connection from DatabaseWrapper
            Connection connection = databaseWrapper.connect();
            connection.setAutoCommit(false);  // Enable transaction management

                String registerEmissionsSQL = "INSERT INTO RegisteredEmissions (username,emission,make,model,year,dateOfRegistration, distance) VALUES (?,?,?, ?,?, ?,?); ";
                //ON CONFLICT (make) DO NOTHING
                PreparedStatement registerEmissionStmt = connection.prepareStatement(registerEmissionsSQL);
                // Add make insert to batch
                registerEmissionStmt.setString(1, user);
                registerEmissionStmt.setInt(2,getCarCarbonEmission());
                registerEmissionStmt.setString(3,carMake);
                registerEmissionStmt.setString(4,carModel);
                registerEmissionStmt.setInt(5,Integer.parseInt(carYear));
                Timestamp timestamp = Timestamp.valueOf(LocalDateTime.now());
                registerEmissionStmt.setTimestamp(6, timestamp);
                registerEmissionStmt.setInt(7,distance);

                // Execute batch insert for a registeredEmissionCalculation
                //registerEmissionStmt.executeBatch();

            int rowsInserted = registerEmissionStmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("New rows were inserted successfully!");
            }
                // Commit transaction
            connection.commit();
            registerEmissionStmt.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("couldn't insert emission into database");
        }
    }
}

