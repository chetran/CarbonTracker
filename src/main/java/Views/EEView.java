package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.*;

public class EEView extends JPanel {
    private JComboBox<String> countryDropdown;
    private JTextField kwhInput;
    private JLabel resultLabel;
    private JButton calculateButton;
    private JButton returnToUserInfoButton;
    private JButton average;
    public EEView(Set<String> countries) {
        setSize(800, 400);
        setupUI(countries);
    }
    public void updateEmission (double value) {
        resultLabel.setText("Carbon Emission: " + String.format("%.1f", value) + " kg CO2.");
    }
    public void setCalcAction(ActionListener a) {
        calculateButton.addActionListener(a);
    }
    public void setReturnToUserInfoAction(ActionListener action) {
        returnToUserInfoButton.addActionListener(action);
    }

    public void setAverageAction(ActionListener action) {
        average.addActionListener(action);
    }
    public String getSelectedCountry() {
        Object country = countryDropdown.getSelectedItem();
        if (country == null) {
            return null;
        }
        return country.toString();
    }
    public float getKWH() {
        return Float.valueOf(kwhInput.getText().strip());
    }

    public void setKwhInput(double value) {
        kwhInput.setText(String.format(Locale.US, "%.1f", value));
    }

    public void reset() {
        kwhInput.setText("");
        resultLabel.setText("Carbon Emission: ");
    }
    private void setupUI(Set<String> countries) {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 5, 5, 10)); // Add padding around the panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20); // Space between components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Electrical Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(34, 139, 34)); // Dark green color
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // Country dropdown (sorted alphabetically)
        List<String> sortedCountries = sortItems(countries);
        countryDropdown = new JComboBox<>(sortedCountries.toArray(new String[0]));
        countryDropdown.setToolTipText("Select the country you reside in");

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Select a country:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(countryDropdown, gbc);

        // Usage input field
        gbc.gridwidth = 3;
        kwhInput = new JTextField();
        kwhInput.setToolTipText("Enter the electrical usage in kwh (e.g., 100)");

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Electrical Usage (kwh):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        add(kwhInput, gbc);

        average = new JButton("Get average/day");
        gbc.gridx = 2;
        gbc.gridy = 4;

        add(average, gbc);

        // Submit button
        calculateButton = new JButton("Calculate Emissions");
        calculateButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        calculateButton.setBackground(new Color(70, 130, 180)); // Steel blue color
        calculateButton.setForeground(Color.BLACK); // White text
        calculateButton.setToolTipText("Click to calculate the electrical carbon emissions");
        calculateButton.setFocusPainted(false); // Remove focus border

        gbc.gridwidth = 3;
        gbc.gridx = 0;
        gbc.gridy = 5;
        add(calculateButton, gbc);

         // Return to User Info Button 
        returnToUserInfoButton = new JButton("Return to User Info");
        gbc.gridy = 7;
        add(returnToUserInfoButton, gbc);

        // Label to display result
        resultLabel = new JLabel("Carbon Emission: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        resultLabel.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 6;
        add(resultLabel, gbc);
    }
    private List<String> sortItems(Set<String> unsortedItems) {
        List<String> items = new ArrayList<>(unsortedItems);
        Collections.sort(items);
        return items;
    }
}
