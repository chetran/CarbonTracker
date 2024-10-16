package Views;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.block.BlockBorder;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.data.category.DefaultCategoryDataset;

import POJO.RoundedButton;

import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

public class StatView extends JPanel {
    private ChartPanel chartPanel;
    private RoundedButton returnToUserInfoButton;

    public void setReturnToUserInfoAction(ActionListener action) {
        returnToUserInfoButton.addActionListener(action);
    }

    public StatView() {
       
        setLayout(new BorderLayout());
        // Change colors for the button here. setUpReturnButton(Panelbgc: to match the the bgc of the chart panel, button color)
        setUpReturnButton("#D7EEC8", "#678552");

    }

    public void displayChart(Map<Integer, Double> emissions) {
        // Create a dataset for the bar chart
        DefaultCategoryDataset dataset = createDataset(emissions);

        // Create the bar chart
        JFreeChart chart = ChartFactory.createBarChart(
                "CO2 Emissions by Month", 
                "Month",                 
                "Emissions (kg CO2)",      
                dataset                    
        );

        // Change colors in this method. (customizeChart(chart, background color, chart color))
        customizeChart(chart, "#D7EEC8", "#F88158"); 

    
        if (chartPanel != null) {
            remove(chartPanel); 
        }
        chartPanel = new ChartPanel(chart);
        add(chartPanel, BorderLayout.CENTER);
        revalidate();
        repaint();

    }

    private DefaultCategoryDataset createDataset(Map<Integer, Double> emissions) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    
        if (emissions != null && !emissions.isEmpty()) {
            for (Map.Entry<Integer, Double> entry : emissions.entrySet()) {
                int month = entry.getKey();
                double emission = entry.getValue();
                dataset.addValue(emission, "Emissions", getMonthName(month)); 
            }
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


    private void customizeChart(JFreeChart chart, String bgc, String chartColor) {

        chart.setBackgroundPaint(Color.decode(bgc));    

        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.BLUE);
        
        
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, Color.decode(chartColor));
        renderer.setDrawBarOutline(true);
        renderer.setSeriesOutlinePaint(0, Color.BLACK);
        renderer.setBarPainter( new StandardBarPainter() );
        
         // prevents bars from being too wide
         renderer.setMaximumBarWidth(0.1);

        // Customize title and axes
        chart.getTitle().setFont(new Font("Helvetica", Font.BOLD, 18));
        plot.getDomainAxis().setLabelFont(new Font("Helvetica", Font.PLAIN, 14));
        plot.getRangeAxis().setLabelFont(new Font("Helvetica", Font.PLAIN, 14));
    
    
         // Change the legend background color
    chart.getLegend().setBackgroundPaint(Color.decode(bgc)); 
    chart.getLegend().setFrame(BlockBorder.NONE);
}


private void setUpReturnButton(String panelBGC, String buttonColor){

JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

returnToUserInfoButton = new RoundedButton("Home");
returnToUserInfoButton.setPreferredSize(new Dimension(100, 50));
returnToUserInfoButton.setFont(new Font("Helvetica", Font.PLAIN, 20));
buttonPanel.add(returnToUserInfoButton);
buttonPanel.setBackground(Color.decode(panelBGC));

add(buttonPanel, BorderLayout.NORTH);

}


    // Method to update the chart with new data points
    public void updateChart(Map<Integer, Double> emissions) {
        displayChart(emissions);
    }
}
