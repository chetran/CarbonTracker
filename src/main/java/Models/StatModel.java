package Models;

import org.jfree.data.time.Month;
import org.jfree.data.time.TimeSeries;

import java.util.HashMap;
import java.util.Map;

public class StatModel {
    private Map<String, Map<Integer, Double>> userEmissions; // Store emissions per user
    private TimeSeries series; // TimeSeries for visualization

    public StatModel() {
        userEmissions = new HashMap<>();
        series = new TimeSeries("CO2 Emissions");
    }

    public void addEmission(String username, int month, double emission) {
        userEmissions.putIfAbsent(username, new HashMap<>());
        Map<Integer, Double> emissions = userEmissions.get(username);
        
   
        emissions.put(month, emissions.getOrDefault(month, 0.0d) + emission);
        
     
        series.addOrUpdate(new Month(month, 2024), emissions.get(month)); // Adjust year as necessary
    }


    public void loadEmissions(String username, Map<Integer, Double> emissionsMap) {
        userEmissions.putIfAbsent(username, new HashMap<>()); // Create a new entry for the user if it doesn't exist
        Map<Integer, Double> userEmissionsForUser = userEmissions.get(username);
    
        for (Map.Entry<Integer, Double> entry : emissionsMap.entrySet()) {
            int month = entry.getKey(); // Month (1-12)
            double emission = entry.getValue(); // Emissions for that month
    
            try {
                // Validate month
                if (month < 1 || month > 12) {
                    throw new IllegalArgumentException("Month must be between 1 and 12. Invalid month: " + month);
                }
    
                // Store in the user's emissions map
                userEmissionsForUser.put(month, emission); // Store the emissions for this month
                
                // Update the TimeSeries for visualization
                series.addOrUpdate(new Month(month, 2024), emission);
            } catch (IllegalArgumentException e) {
                System.err.println("Error loading emission for month " + month + ": " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred while loading emissions: " + e.getMessage());
            }
        }
    }
    


    public void resetEmissions(String username) {
        userEmissions.remove(username); // Remove the specific user's emissions data
        System.out.println("Emissions data for user " + username + " has been reset.");
    }

    public Map<Integer, Double> getEmissions(String username) {
        return userEmissions.getOrDefault(username, new HashMap<>()); // Return emissions for specific user
    }
}