package ApiManager;

import org.json.JSONObject;

import ApiManager.AirportIATASearch;
import java.io.File;
import java.util.HashMap;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Set;

public class CarbonWrapper {
    private final CarbonHTTP cHTTPs;
    private final Connection conn;
    private Set<String> makes;

    public CarbonWrapper(String apiKey, DBWrapper db) {
        this.cHTTPs = new CarbonHTTP(apiKey);
        String path = "assets/vehicles.ser";
        File file = new File(path);
        if (file.exists()) {
            this.vehicles = CarbonFileManager.loadVehicles(path);
        } else {
            getAllVehicles();
            CarbonFileManager.serializeData(vehicles);
        }
    }
    public static void main(String[] args) {
        // For test purposes
        CarbonWrapper cw = new CarbonWrapper("7jjUps6OEDbltYqmvAWO0Q");
        Scanner scanner = new Scanner(System.in);
        System.out.println(cw.estimateFlightEmission(1, "Gothenburg", "Baghdad"));
    }

    public Set<String> getModelYears(String make, String model) {
        return vehicles.get(make).get(model).keySet();
        this.conn = db.connection();
        generateMakes();
    }

    public static void main(String[] args) {
        CarbonWrapper cw = new CarbonWrapper(CarbonFileManager.getApi(), new DBWrapper());
        System.out.println(cw.estimateCarEmission("Volvo", "V40", "2000", 1));
    }
    public double estimateCarEmission(String make, String model, String year,  int km) {
        String jsonData = String.format("""
                {
                  "type": "vehicle",
                  "distance_unit": "km",
                  "distance_value": %d,
                  "vehicle_model_id": "%s"
                }
                """, km, getID(make, model, year));
        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", jsonData));
        return json.getJSONObject("data").getJSONObject("attributes").getDouble("carbon_kg");
    }
    public double estimateEleEmission(double kwh, String country) {
        String stringJson = String.format("""
                {
                    "type": "electricity",
                    "electricity_unit": "kwh",
                    "electricity_value": %s,
                    "country": "%s"
                }
                """, Double.valueOf(kwh), country);
        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", stringJson));
        return json.getJSONObject("data").getJSONObject("attributes").getFloat("carbon_kg");
    }

    public int estimateFlightEmission(int passengers, String airport1, String airport2) {
        String iataCode1 = AirportIATASearch.getIATACode(airport1);
        String iataCode2 = AirportIATASearch.getIATACode(airport2);

        if (iataCode1 == null || iataCode2 == null || iataCode1 == "" || iataCode2 == ""  ) {
            throw new IllegalArgumentException("Invalid airport name");
        }
        else if (passengers < 1) {
            throw new IllegalArgumentException("Invalid number of passengers");
        } else if (iataCode1.equals(iataCode2)) {
            throw new IllegalArgumentException("Departure and destination airports are the same");
        } else {
            System.err.println(iataCode1);
            System.err.println(iataCode2);
        }

        String stringJson = String.format("""
                {
                    "type": "flight",
                    "passengers": %d,
                    "legs": [
                        {"departure_airport": "%s", "destination_airport": "%s"}
                    ]
                }
                """, passengers, iataCode1, iataCode2);


        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", stringJson));
        return json.getJSONObject("data").getJSONObject("attributes").getInt("carbon_g");
    }

    private void getAllVehicles() {
        this.vehicles = new HashMap<>();
        CarbonInfo[] vehicleMakes = CTJsonConverter.getList(cHTTPs.GETRequest("vehicle_makes"));
        // Not very efficient process however it shouldn't be used that often
        for (CarbonInfo make : vehicleMakes) {
            CarbonInfo[] modelList  = CTJsonConverter.getList(cHTTPs.GETRequest("vehicle_makes/" + make.data.id + "/vehicle_models"));
            HashMap<String, HashMap<String, String>> models = new HashMap<>();
            HashMap<String, String> modelyear = new HashMap<>();
            for (CarbonInfo model : modelList ) {
                if (!models.containsKey(model.data.attributes.name.toLowerCase())) {
                    models.put(model.data.attributes.name, modelyear);
                }
                modelyear.put(String.valueOf(model.data.attributes.year), model.data.id);
            }
            vehicles.put(make.data.attributes.name, models);
        }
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
    

    public Set<String> getAllMakes() {
        return this.makes;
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
}
