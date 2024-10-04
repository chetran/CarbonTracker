package ApiManager;

import org.json.JSONObject;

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
