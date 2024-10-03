package Models;

import org.jfree.data.time.Month;
import org.jfree.data.time.TimeSeries;

import java.util.HashMap;
import java.util.Map;

public class StatModel {
    private Map<Integer, Double> emissions; // Monthly emissions
    private TimeSeries series; // TimeSeries for visualization

    public StatModel() {
        emissions = new HashMap<>();
        series = new TimeSeries("CO2 Emissions");
    }

    public void addEmission(int month, double emission) {

        // Retrieve current month's emissions, or initialize to 0
        double currentMonthEmissions = emissions.getOrDefault(month, 0.0d);

        currentMonthEmissions += emission;

        // Update the emissions map
        emissions.put(month, currentMonthEmissions);

        // Update the TimeSeries with the current month's emissions
        series.addOrUpdate(new Month(month, 2024), currentMonthEmissions); 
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

                addEmission(month, emission); 

            } catch (IllegalArgumentException e) {
                System.err.println("Error loading emission for month " + month + ": " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred while loading emissions: " + e.getMessage());
            }
        }
    }

    public Map<Integer, Double> getEmissions() {
        return emissions; // Return the map of emissions
    }

    public TimeSeries getTimeSeries() {
        return series; // Return the TimeSeries for visualization
    }
}
