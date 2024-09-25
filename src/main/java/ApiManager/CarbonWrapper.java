package ApiManager;

import POJO.CarbonInfo;
import org.json.JSONObject;

import java.io.File;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class CarbonWrapper {
    private final CarbonHTTP cHTTPs;
    private HashMap<String, HashMap<String, HashMap<String, String>>> vehicles;
    public CarbonWrapper() {
        this(System.getenv("ApiManager"));
    }
    public CarbonWrapper(String apiKey) {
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
}
