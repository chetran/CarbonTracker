package ApiManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AirportIATASearch {

    public static String getIATACode(String searchQuery) {
        String csvFile = "assets/airport-codes.csv";
        String line;
        String splitBy = ",";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(splitBy);

                if (fields.length >= 9) {
                    String airportName = fields[2].toLowerCase(); 
                    String iataCode = fields[9];

                    if (airportName.contains(searchQuery.toLowerCase())) {
                        return iataCode.toLowerCase();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return null;
    }

    public static void main(String[] args) {
        String searchQuery = "Arlanda Airport"; 
        String iataCode = getIATACode(searchQuery);

        if (iataCode != null) {
            System.out.println("IATA Code for " + searchQuery + ": " + iataCode);
        } else {
            System.out.println("No matching airport found for: " + searchQuery);
        }
    }
}
