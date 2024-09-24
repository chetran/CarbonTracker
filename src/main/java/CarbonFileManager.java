import java.io.*;
import java.util.HashMap;

public class CarbonFileManager {
    public static HashMap<String, HashMap<String, HashMap<String, String>>> loadVehicles(String path) {
        HashMap<String, HashMap<String, HashMap<String, String>>> vehicles = new HashMap<>();
        try (FileInputStream fileIn = new FileInputStream(path);
            ObjectInputStream in = new ObjectInputStream(fileIn)) {
            return (HashMap<String, HashMap<String, HashMap<String, String>>>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }
    public static void serializeData(HashMap<String, HashMap<String, HashMap<String, String>>> vehicles) {
        try (FileOutputStream fileOut = new FileOutputStream("assets/vehicles.ser");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(vehicles);
            System.out.println("vehicles data serialized successfully!");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

}
