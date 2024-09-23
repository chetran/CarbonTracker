import POJO.CarbonInfo;
import org.json.JSONObject;

import java.io.*;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class CarbonWrapper {
    private final CarbonHTTP cHTTPs;
    private HashMap<String, HashMap<String, HashMap<String, String>>> vehicles;
    public CarbonWrapper() {
        this(System.getenv("CarbonAPI"));
    }
    public CarbonWrapper(String apiKey) {
        this.cHTTPs = new CarbonHTTP(apiKey);
        this.vehicles = new HashMap<>();
        loadVehicles();

    }
    public static void main(String[] args) {
        // For test purposes
        CarbonWrapper cw = new CarbonWrapper("7jjUps6OEDbltYqmvAWO0Q");
        Scanner scanner = new Scanner(System.in);
        System.out.println(cw.estimateEleEmission("1", "se"));

    }

    public Set<String> getAllMakes() {
        return vehicles.keySet();
    }

    public Set<String> getModels(String make) {
        return vehicles.get(make).keySet();
    }

    public Set<String> getModelYears(String make, String model) {
        return vehicles.get(make).get(model).keySet();
    }

    public int estimateCarEmission(String make, String model, String year,  int km) {
        String jsonData = String.format("""
                {
                  "type": "vehicle",
                  "distance_unit": "km",
                  "distance_value": %d,
                  "vehicle_model_id": "%s"
                }
                """, km, vehicles.get(make).get(model).get(year));
        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", jsonData));
        return json.getJSONObject("data").getJSONObject("attributes").getInt("carbon_g");
    }

    public int estimateEleEmission(String kwh, String country) {
        String stringJson = String.format("""
                {
                    "type": "electricity",
                    "electricity_unit": "kwh",
                    "electricity_value": %s,
                    "country": "%s"
                }
                """, Integer.valueOf(kwh), country);
        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", stringJson));
        return json.getJSONObject("data").getJSONObject("attributes").getInt("carbon_g");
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

    private void getAllVehicles() {
        CarbonInfo[] vehicleMakes = CTJsonConverter.getList(cHTTPs.GETRequest("vehicle_makes"));
        // Not very efficient process however it shouldn't be used that often
        for (CarbonInfo make : vehicleMakes) {
            CarbonInfo[] modelList  = CTJsonConverter.getList("vehicle_makes/" + make.data.id + "/vehicle_models");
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
