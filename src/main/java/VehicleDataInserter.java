import POJO.CarbonInfo;
import com.fasterxml.jackson.databind.ObjectMapper;

import ApiManager.DatabaseWrapper;
import Models.CTModel;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;

public class VehicleDataInserter {
    private final String apiKey;
    private final HttpClient client;
    private final ObjectMapper objectMapper;
    private CTModel model;
    private final DatabaseWrapper dbWrapper;  // Use DatabaseWrapper for connection

    public VehicleDataInserter(String apiKey, DatabaseWrapper dbWrapper) {
        this.apiKey = apiKey;
        this.client = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.dbWrapper = dbWrapper;
        this.model = new CTModel(apiKey);
    }

    // Method to insert vehicle makes and models into the database
    public void insertVehicleDataIntoDatabase() {
        try {
            // Get database connection from DatabaseWrapper
            Connection connection = dbWrapper.connect();
            connection.setAutoCommit(false);  // Enable transaction management

            // Delete all rows from the tables as a precaution
            String deleteModelsSQL = "DELETE FROM CarModels";
            String deleteMakesSQL = "DELETE FROM CarMakes";
            connection.prepareStatement(deleteModelsSQL).executeUpdate();
            connection.prepareStatement(deleteMakesSQL).executeUpdate();

            System.out.println("All rows deleted from CarMakes and CarModels.");

            JSONArray response = GETRequest("vehicle_makes");

            if (response != null) {
                String insertMakeSQL = "INSERT INTO CarMakes (make, id, nrOfModels) VALUES (?, ?, ?) ON CONFLICT (make) DO NOTHING";
                String insertModelSQL = "INSERT INTO CarModels (id, make, model, year) VALUES (?, ?, ?, ?) ON CONFLICT (make, model, year) DO NOTHING";

                PreparedStatement insertMakeStmt = connection.prepareStatement(insertMakeSQL);
                PreparedStatement insertModelStmt = connection.prepareStatement(insertModelSQL);

                // Loop through the vehicle makes
                for (int i = 0; i < response.length(); i++) {
                    JSONObject makeData = response.getJSONObject(i).getJSONObject("data");
                    String makeName = makeData.getJSONObject("attributes").getString("name");
                    String makeId = makeData.getString("id");
                    int nrOfModels = makeData.getJSONObject("attributes").getInt("number_of_models");

                    // Add make insert to batch
                    insertMakeStmt.setString(1, makeName);
                    insertMakeStmt.setString(2, makeId);
                    insertMakeStmt.setInt(3, nrOfModels);
                    insertMakeStmt.addBatch();

                    // Fetch models for the make and add to batch
                    HashMap<String, HashMap<String, String>> models = new HashMap<>();
                    getModelsForMake(makeId, models);

                    for (String modelName : models.keySet()) {
                        HashMap<String, String> modelYears = models.get(modelName);

                        for (String modelYear : modelYears.keySet()) {
                            String modelId = modelYears.get(modelYear);

                            // Add model insert to batch
                            insertModelStmt.setString(1, modelId);
                            insertModelStmt.setString(2, makeName);
                            insertModelStmt.setString(3, modelName);  // Model names without normalization
                            insertModelStmt.setInt(4, Integer.parseInt(modelYear));
                            insertModelStmt.addBatch();
                        }
                    }
                }

                // Execute batch insert for CarMakes and CarModels
                insertMakeStmt.executeBatch();
                insertModelStmt.executeBatch();

                // Commit transaction
                connection.commit();
                System.out.println("Vehicle data successfully inserted into the database.");
            } else {
                System.out.println("Failed to fetch vehicle makes.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to get vehicle models for a specific make using the API
    private void getModelsForMake(String makeId, HashMap<String, HashMap<String, String>> models) throws Exception {
        JSONArray response = GETRequest("vehicle_makes/" + makeId + "/vehicle_models");

        if (response != null) {
            // Deserialize the response into an array of CarbonInfo objects
            CarbonInfo[] modelList = objectMapper.readValue(response.toString(), CarbonInfo[].class);

            // Iterate through each model in the model list
            for (CarbonInfo model : modelList) {
                String modelName = model.data.attributes.name.toLowerCase();  // Use model names as they are
                String modelId = model.data.id;
                String modelYear = String.valueOf(model.data.attributes.year);

                // If the model doesn't exist yet, add a new map for years
                if (!models.containsKey(modelName)) {
                    models.put(modelName, new HashMap<>());
                }

                // Add the year and model ID to the specific model's year map
                models.get(modelName).put(modelYear, modelId);
            }
        } else {
            System.out.println("Failed to fetch models for make ID: " + makeId);
        }
    }

    // GET Request method for making API requests
    private JSONArray GETRequest(String endpoint) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.carboninterface.com/api/v1/" + endpoint))
                .header("Authorization", "Bearer " + apiKey)
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new JSONArray(response.body());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Main method to run the VehicleDataInserter
    public static void main(String[] args) {
        // Initialize the DatabaseWrapper with database connection details
        DatabaseWrapper dbWrapper = new DatabaseWrapper(
                System.getenv("DB_URL"),
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD")
        );

        // Fetch the API key from environment variables
        String apiKey = System.getenv("CarbonAPI");

        // Create an instance of VehicleDataInserter
        VehicleDataInserter inserter = new VehicleDataInserter(apiKey, dbWrapper);

        // Insert vehicle data into the database
        inserter.insertVehicleDataIntoDatabase();
    }


}
