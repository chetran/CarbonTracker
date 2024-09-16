import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class CTView extends JPanel {

    // Dropdowns and input fields
    private JComboBox<String> carMakeDropdown;
    private JComboBox<String> carModelDropdown;
    private JTextField distanceInput;
    private JLabel resultLabel;

    // Data structure to hold car makes, models, and vehicle_model_id (for estimation request)
    private HashMap<String, HashMap<String, String>> carData;

    public CTView() {
        setSize(500, 350);
        
        // Load serialized car data
        carData = new HashMap<>();
        loadCarDataFromFile();

        // UI Components
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding around the panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Space between components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Car Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(34, 139, 34)); // Dark green color
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // Car make dropdown (sorted alphabetically)
        List<String> sortedMakes = new ArrayList<>(carData.keySet());
        Collections.sort(sortedMakes);  // Sort car makes alphabetically
        carMakeDropdown = new JComboBox<>(sortedMakes.toArray(new String[0]));
        carMakeDropdown.setToolTipText("Select the make of the car");

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Select Car Make:"), gbc);
        carMakeDropdown.addActionListener(e -> updateModelDropdown());  // Update models when make is selected idk if this is supposed to be here or controller/model
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(carMakeDropdown, gbc);

        // Car model dropdown (empty at start)
        carModelDropdown = new JComboBox<>();
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Select Car Model:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(carModelDropdown, gbc);

        carModelDropdown.setToolTipText("Select the model of the car");

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Select Car Model:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(carModelDropdown, gbc);

        // Distance input field
        distanceInput = new JTextField();
        distanceInput.setToolTipText("Enter the distance traveled in kilometers (e.g., 100)");

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Distance Traveled (km):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(distanceInput, gbc);

        // Submit button
        JButton calculateButton = new JButton("Calculate Emissions");
        calculateButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        calculateButton.setBackground(new Color(70, 130, 180)); // Steel blue color
        calculateButton.setForeground(Color.WHITE); // White text
        calculateButton.setToolTipText("Click to calculate the carbon emissions");
        calculateButton.setFocusPainted(false); // Remove focus border

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(calculateButton, gbc);

        // Label to display result
        resultLabel = new JLabel("Carbon Emission: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        resultLabel.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(resultLabel, gbc);

        // Add panel to the frame
        add(panel);

        setVisible(true);
    }

    // Load car data from the serialized file (the file Che fixed)
    private void loadCarDataFromFile() {
        try (FileInputStream fileIn = new FileInputStream("vehicles.ser");
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            carData = (HashMap<String, HashMap<String, String>>) in.readObject();
            System.out.println("Car data loaded from file.");
        } catch (Exception e) {
            System.err.println("Error loading car data: " + e.getMessage());
        }
    }
        // Update the car model dropdown based on the selected make
        private void updateModelDropdown() {
            String selectedMake = (String) carMakeDropdown.getSelectedItem();
            if (selectedMake != null) {
                HashMap<String, String> modelsMap = carData.get(selectedMake.toLowerCase());
                // Sort the models alphabetically
                List<String> sortedModels = new ArrayList<>(modelsMap.keySet());
                Collections.sort(sortedModels);  // Sort models alphabetically
                carModelDropdown.removeAllItems();
                for (String model : sortedModels) {
                    carModelDropdown.addItem(model);  // Add each model to the dropdown
                }
            }
        }
 
/*  Just for testing on previous version   
 public static void main(String[] args) {
    	
        JFrame frame = new JFrame("Carbon Emission Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);

        CTView panel = new CTView();
        frame.add(panel);

        frame.setVisible(true);
    } */
}
