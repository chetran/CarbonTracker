import POJO.CarbonInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONObject;

import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Scanner;
public class CarbonWrapper {
    private final String apiKey;
    private final HttpClient client;
    private final ObjectMapper objectMapper;
    private HashMap<String, HashMap<String, String>> vehicles;
    public CarbonWrapper(String apiKey) {
        this.apiKey = apiKey;
        this.client = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.vehicles = new HashMap<>();

        // Load all vehicles
        File file = new File("assets/vehicles.ser");
        if (!file.exists()) {
            System.out.println("Need to retrieve all vehicle makes & models.");
            getAllVehicles();
            System.out.println("Successfully retrieved all vehicle makes & models");
        }
        try (FileInputStream fileIn = new FileInputStream("assets/vehicles.ser");
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            vehicles = (HashMap) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        // For test purposes
        String api = "";
        try (Scanner myReader = new Scanner(new File("assets/CarbonAPI.txt"))) {
            api = myReader.nextLine();
            CarbonWrapper cw = new CarbonWrapper(api);
            HashMap<String, HashMap<String, String>> vehicles = cw.getVehicles();

            Scanner scanner = new Scanner(System.in);
            String make ="";
            String model = "";

            while(!vehicles.containsKey(make)) {
                System.out.print("Enter your vehicle make: ");
                make = scanner.nextLine().toLowerCase(); // Reads a line of text
            }

            for (String m : vehicles.get(make).keySet()) {
                System.out.print(m+ ", ");
            }
            System.out.println();

            while(!vehicles.get(make).containsKey(model)) {
                System.out.print("Enter your vehicle model: ");
                model = scanner.nextLine().toLowerCase(); // Reads a line of text

            }

            System.out.print("Enter how far you've traveled (km): ");
            int km = scanner.nextInt(); // Reads a line of text

            String vehicleID = vehicles.get(make).get(model);
            String jsonData = String.format("""
                {
                  "type": "vehicle",
                  "distance_unit": "km",
                  "distance_value": %d,
                  "vehicle_model_id": "%s"
                }
                """, km, vehicleID);
            JSONObject json = cw.POSTRequest("estimates", jsonData);
            System.out.println("Your estimated C02 emission: " + json.getJSONObject("data").getJSONObject("attributes").getInt("carbon_g") + " g");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public JSONObject POSTRequest(String type, String jsonString) {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://www.carboninterface.com/api/v1/" + type))
            .header("Authorization", "Bearer " + apiKey)
            .header("Content-Type",     "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonString, StandardCharsets.UTF_8)) // Set the request body
            .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new JSONObject(response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new JSONObject("{false}");
    }
    private String GETRequest(String type) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.carboninterface.com/api/v1/" + type))
                .header("Authorization", "Bearer " + this.apiKey)
                .header("Content-Type", "application/json")
                .build();

        // Send the request and receive the response
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "{\"message\":\"failed to send GET request\"}";
    }
    private CarbonInfo[] getList(String type) {
        String list = GETRequest(type);
        try {
            return objectMapper.readValue(list, CarbonInfo[].class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    private void getAllVehicles() {
        CarbonInfo[] vehicleMakes = getList("vehicle_makes");
        // Not very efficient process however it shouldn't be used that often
        for (CarbonInfo make : vehicleMakes) {
            CarbonInfo[] modelList  = getList("vehicle_makes/" + make.data.id + "/vehicle_models");
            HashMap<String, String> models = new HashMap<>();
            for (CarbonInfo model : modelList ) {
                models.put(model.data.attributes.name.toLowerCase(), model.data.id);
            }
            vehicles.put(make.data.attributes.name.toLowerCase(), models);
        }
        serializeData();
    }

    private void serializeData() {
        try (FileOutputStream fileOut = new FileOutputStream("assets/vehicles.ser");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(vehicles);
            System.out.println("vehicles data serialized successfully!");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    public HashMap<String, HashMap<String, String>> getVehicles() {
        return vehicles;
    }
}
