import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashSet;
import java.util.Set;

public class CTModel {

    private CarbonWrapper carbonWrapper;
    private DatabaseWrapper databaseWrapper;
    private String carMake, carModel, carYear;
    private int distance;

    // Constructor initializing CarbonWrapper and DatabaseWrapper
    public CTModel(String apiKey) {
        carbonWrapper = new CarbonWrapper(apiKey);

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

    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    // Carbon emission estimation via the API can still use CarbonWrapper
    public int getCarCarbonEmission() {
        return carbonWrapper.estimateCarEmission(this.carMake, this.carModel, this.carYear, this.distance);
    }
}
