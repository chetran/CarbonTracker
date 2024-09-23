import POJO.CarbonInfo;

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
        String make ="";
        String model = "";
        String year = "";

        for (String m : cw.getAllMakes()) {
            System.out.print(m+ ", ");
        }
        System.out.println();

        System.out.print("Enter your vehicle make: ");
        make = scanner.nextLine(); // Reads a line of text

        for (String m : cw.getModels(make)) {
            System.out.print(m+ ", ");
        }
        System.out.println();

        System.out.print("Enter your vehicle model: ");
        model = scanner.nextLine(); // Reads a line of text

        System.out.println(String.format("%s %s, supported year models: ", make, model));
        for (String y : cw.getModelYears(make, model)) {
            System.out.println(" -" + y);
        }
        System.out.print("Enter your model year: ");
        year = scanner.nextLine();

        System.out.print("Enter how far you've traveled (km): ");
        int km = scanner.nextInt(); // Reads a line of text

        int emission = cw.estimateCarEmission(make, model, year, km);
        System.out.println(String.format("""
                ------------------------------------------
                Car: %s %s %s, Distance: %d km,
                has an estimated CO2 Emission of %d g
                ------------------------------------------
                """, make, model, year , km, emission));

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
        return cHTTPs.POSTRequest("estimates", jsonData).getJSONObject("data").getJSONObject("attributes").getInt("carbon_g");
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
