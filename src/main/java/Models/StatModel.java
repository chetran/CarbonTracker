package Models;

import org.jfree.data.time.Month;
import org.jfree.data.time.TimeSeries;
import java.util.HashMap;
import java.util.Map;

public class StatModel {
    private Map<Integer, Float> emissions; // Integer for month (1-12) and emissions
    private TimeSeries series; // TimeSeries for visualization
    private float cumulativeEmissions;
    public StatModel() {
        emissions = new HashMap<>();
        series = new TimeSeries("CO2 Emissions");
        cumulativeEmissions = 0; // Initialize cumulative emissions
    }

 
    public void addEmission(int month, float emission) {
        cumulativeEmissions += emission; // Update cumulative emissions
        
        // Store the cumulative emissions for that month
        emissions.put(month, cumulativeEmissions); // Always store cumulative
        
        // Update TimeSeries
        series.addOrUpdate(new Month(month, 2024), cumulativeEmissions); // Adjust year as necessary
    }
    
    

    public Map<Integer, Float> getEmissions() {
        return emissions;
    }

    public TimeSeries getTimeSeries() {
        return series; 
    }

    public void loadEmissions(Map<Integer, Float> emissionsMap) {
        for (Map.Entry<Integer, Float> entry : emissionsMap.entrySet()) {
            int month = entry.getKey(); // Month (1-12)
            float emission = entry.getValue();
    
            try {

                // Validate month
                if (month < 1 || month > 12) {
                    throw new IllegalArgumentException("Month must be between 1 and 12. Invalid month: " + month);
                }

                emissions.put(month, emission);

                // Add to TimeSeries for visualization
                series.addOrUpdate(new Month(month, 2024), emission); // Adjust year as necessary
            } catch (IllegalArgumentException e) {
                System.err.println("Error loading emission for month " + month + ": " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred while loading emissions: " + e.getMessage());
            }
        }
    }
    

}