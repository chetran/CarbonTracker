package Views;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

public class StatView extends JPanel {
    private ChartPanel chartPanel;
    private JButton returnToUserInfoButton;

    public void setReturnToUserInfoAction(ActionListener action) {
        returnToUserInfoButton.addActionListener(action);
    }

    public StatView() {
        setLayout(new BorderLayout());
        returnToUserInfoButton = new JButton("Return to user info");
        add(returnToUserInfoButton, BorderLayout.SOUTH);
    }

    // Method to display the bar chart with emissions data
    public void displayChart(Map<Integer, Float> emissions) {
        
        // Create a dataset for the bar chart
        CategoryDataset dataset = createDataset(emissions);

        // Create the bar chart
        JFreeChart chart = ChartFactory.createBarChart(
                "CO2 Emissions by Month", 
                "Month",                 
                "Emissions (g CO2)",      
                dataset                    
        );

        if (chartPanel != null) {
            remove(chartPanel); // Remove existing chart panel if it exists
        }
        chartPanel = new ChartPanel(chart);
        add(chartPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }


        // Create the dataset for the bar chart
    private CategoryDataset createDataset(Map<Integer, Float> emissions) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // Add the emissions data to the dataset
        for (Map.Entry<Integer, Float> entry : emissions.entrySet()) {
            int month = entry.getKey();
            double emission = entry.getValue();
            dataset.addValue(emission, "Emissions", getMonthName(month)); // 
        }

        return dataset;
    }


     // Helper method to get the month name from the month number
     private String getMonthName(int month) {
        String[] monthNames = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        return monthNames[month - 1]; 
    }

    // Method to update the chart with new data points
    public void updateChart(Map<Integer, Float> emissions) {
        displayChart(emissions);
    }
}
