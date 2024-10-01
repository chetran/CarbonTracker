package ApiManager;

import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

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
    public static Set<String> loadCountries(String path) {
        Set<String> countries = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                countries.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return countries;
    }

    public static String getApi() {
        try (Scanner scanner = new Scanner(new File("assets/CarbonAPI.txt"))) {
            return scanner.nextLine().strip();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static void main(String[] args) {
        System.out.println(loadCountries("assets/supportedCountries.txt"));
    }
}
