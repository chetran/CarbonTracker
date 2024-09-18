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
import java.util.Set;

public class CarbonWrapper {
    private final String apiKey;
    private final HttpClient client;
    private final ObjectMapper objectMapper;
    private HashMap<String, HashMap<String, HashMap<Integer, String>>> vehicles;

    public CarbonWrapper() {
        this(System.getenv("CarbonAPI"));
    }
    public CarbonWrapper(String apiKey) {
        this.apiKey = apiKey;
        this.client = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.vehicles = new HashMap<>();
        apiChecker();
        loadVehicles();

    }

    public static void main(String[] args) {
        // For test purposes

        CarbonWrapper cw = new CarbonWrapper("UNUVzogK1xMZ3MgEu3BQ");
        Scanner scanner = new Scanner(System.in);
        String make ="";
        String model = "";
        Integer year = 0;

        for (String m : cw.getAllMakes()) {
            System.out.print(m+ ", ");
        }
        System.out.println();

        System.out.print("Enter your vehicle make: ");
        make = scanner.nextLine().toLowerCase(); // Reads a line of text

        for (String m : cw.getModels(make)) {
            System.out.print(m+ ", ");
        }
        System.out.println();

        System.out.print("Enter your vehicle model: ");
        model = scanner.nextLine().toLowerCase(); // Reads a line of text

        System.out.println(String.format("%s %s, supported year models: ", make, model));
        for (Integer y : cw.getModelYears(make, model)) {
            System.out.println(" -" + y);
        }
        System.out.print("Enter your model year: ");
        year = scanner.nextInt();

        System.out.print("Enter how far you've traveled (km): ");
        int km = scanner.nextInt(); // Reads a line of text

        JSONObject json = cw.estimateCarEmission(make, model, year, km).getJSONObject("data").getJSONObject("attributes");
        System.out.println(String.format("""
                ------------------------------------------
                Car: %s %s %d, Distance: %d km,
                has an estimated CO2 Emission of %d g
                ------------------------------------------
                """, make, model, json.getInt("vehicle_year") , km, json.getInt("carbon_g")));


        /*
        CarbonWrapper cw = new CarbonWrapper();
        CarbonInfo[] a = cw.getList("vehicle_makes");
        System.out.println(a[6]);
        CarbonInfo[] modelList  = cw.getList("vehicle_makes/" + a[6].data.id + "/vehicle_models");
        HashMap<String, Set<Integer>> volvo_models = new HashMap<>();
        for (CarbonInfo model : modelList) {
            if (volvo_models.containsKey(model.data.attributes.name)) {
                volvo_models.get(model.data.attributes.name).add(model.data.attributes.year);
            } else {
                Set<Integer> model_years = new HashSet<>();
                model_years.add(model.data.attributes.year);
                volvo_models.put(model.data.attributes.name, model_years);
            }
        }

        for (String model : volvo_models.keySet()) {
            System.out.println(model + ": ");
            for (int i : volvo_models.get(model)) {
                System.out.println(" -" + i);
            }
        }

         */

    }

    public Set<String> getAllMakes() {
        return vehicles.keySet();
    }

    public Set<String> getModels(String make) {
        return vehicles.get(make).keySet();
    }

    public Set<Integer> getModelYears(String make, String model) {
        return vehicles.get(make).get(model).keySet();
    }

    public JSONObject estimateCarEmission(String make, String model, int year,  int km) {
        String jsonData = String.format("""
                {
                  "type": "vehicle",
                  "distance_unit": "km",
                  "distance_value": %d,
                  "vehicle_model_id": "%s"
                }
                """, km, vehicles.get(make).get(model).get(year));
        return POSTRequest("estimates", jsonData);
    }

    private void apiChecker() {
        if (this.apiKey == null || this.apiKey.isEmpty()) {
            throw new IllegalArgumentException("API key missing.");
        }
        if (GETRequest("auth").strip().equals("HTTP Token: Access denied.")) {
            throw new IllegalArgumentException("Not a valid API key.");
        }
        System.out.println("Valid API Key");
    }

    private void loadVehicles() {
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

    private JSONObject POSTRequest(String type, String jsonString) {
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
            HashMap<String, HashMap<Integer, String>> models = new HashMap<>();
            HashMap<Integer, String> modelyear = new HashMap<>();
            for (CarbonInfo model : modelList ) {
                if (!models.containsKey(model.data.attributes.name.toLowerCase())) {
                    models.put(model.data.attributes.name.toLowerCase(), modelyear);
                }
                modelyear.put(model.data.attributes.year, model.data.id);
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
}
