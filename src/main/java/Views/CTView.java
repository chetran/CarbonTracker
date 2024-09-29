package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class CTView extends JPanel {
    private JComboBox<String> carMakeDropdown;
    private JComboBox<String> carModelDropdown;
    private JComboBox<String> carYearDropdown;
    private JTextField distanceInput;
    private JLabel inputLabel;
    private JLabel resultLabel;
    private JButton calculateButton;
    private JButton returnToUserInfoButton;
    private JButton mode;
    private int intMode;
    private JTextField dep;
    private JLabel depLabel;
    private JLabel destLabel;
    private JTextField dest;

    private ActionListener currentAction;

    private GridBagConstraints gbc;
    private List<String> carmakes;
    
    public CTView(Set<String> makes) {
        setSize(800, 400);
        setupUI(makes);
    }
    public void updateEmission (int value, int distance) {
        resultLabel.setText("Carbon Emission: " + value + " g CO2 for " + distance + " km.");
    }
    public void setMakeDropdownAction(ActionListener a) {
        carMakeDropdown.addActionListener(a);
    }

    public void setModelDropdownAction(ActionListener a) {
        carModelDropdown.addActionListener(a);
    }

    public void setCalcAction(ActionListener a) {
        currentAction = a;
        calculateButton.addActionListener(a);
    }

    public void setReturnToUserInfoAction(ActionListener action) {
        returnToUserInfoButton.addActionListener(action);
    }

    public String getSelectedMake() {
        Object make = carMakeDropdown.getSelectedItem();
        if (make == null) {
            return null;
        }
        return make.toString();
    }

    public String getSelectedModel() {
        Object model = carModelDropdown.getSelectedItem();
        if (model == null) {
            return null;
        }
        return model.toString();
    }

    public String getSelectedYear() {
        Object year = carYearDropdown.getSelectedItem();
        if (year == null) {
            return null;
        }
        return year.toString();
    }

    public int getDistance() {
        try {
            return Integer.parseInt(distanceInput.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for distance.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return -1; // Or handle the error appropriately
        }
    }
    public int getIntMode() {
        return intMode;
    }

    public void updateModelDropdown(Set<String> models) {
        carModelDropdown.removeAllItems();
        for (String carModel : sortItems(models)) {
            carModelDropdown.addItem(carModel);
        }
    }

    public void updateModelYear(Set<String> years) {
        carYearDropdown.removeAllItems();
        for (String carModelYear : sortItems(years)) {
            carYearDropdown.addItem(carModelYear.toString());
        }
    }

    public void setModeAction(ActionListener action) {
        mode.addActionListener(action);
    }

    public String getDep() {
        return dep.getText().toString().strip();
    }

    public String getDest() {
        return dest.getText().toString().strip();
    }

    public void switchMode() {
        if (distanceInput.isVisible()) {
            distanceInput.setVisible(false);
            inputLabel.setVisible(false);

            dep.setVisible(true);
            dest.setVisible(true);
            depLabel.setVisible(true);
            destLabel.setVisible(true);
            intMode = 0;
        } else {
            distanceInput.setVisible(true);
            inputLabel.setVisible(true);

            dep.setVisible(false);
            dest.setVisible(false);
            depLabel.setVisible(false);
            destLabel.setVisible(false);
            intMode = 1;
        }
    }

    private void setupUI(Set<String> makes) {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding around the panel
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Space between components
        gbc.fill = GridBagConstraints.HORIZONTAL;
        intMode = 1;

        // Title Label
        JLabel titleLabel = new JLabel("Car Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(34, 139, 34)); // Dark green color
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        add(titleLabel, gbc);

        // Car make dropdown (sorted alphabetically)
        List<String> sortedMakes = sortItems(makes);
        this.carmakes = sortedMakes;
        carMakeDropdown = new JComboBox<>(sortedMakes.toArray(new String[0]));
        carMakeDropdown.setToolTipText("Select the make of the car");

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Select Car Make:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(carMakeDropdown, gbc);

        // Car model dropdown (empty at start)
        carModelDropdown = new JComboBox<>();
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Select Car Model:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        add(carModelDropdown, gbc);
        carModelDropdown.setToolTipText("Select the model of the car");

        // Car model year (empty at start)
        carYearDropdown = new JComboBox<>();
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Select Model Year:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(carYearDropdown, gbc);

        carYearDropdown.setToolTipText("Select the model year");

        // Distance input field
        distanceInput = new JTextField();
        distanceInput.setToolTipText("Enter the distance traveled in kilometers (e.g., 100)");

        gbc.gridx = 0;
        gbc.gridy = 4;
        inputLabel = new JLabel("Distance Traveled (km):");
        add(inputLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        add(distanceInput, gbc);

        // invisiable label and textfield
        dep = new JTextField();
        dest = new JTextField();
        depLabel = new JLabel("Departure");
        destLabel = new JLabel("Destination");
        dep.setToolTipText("Enter departure");
        dest.setToolTipText("Enter destination");

        dep.setVisible(false);
        dest.setVisible(false);
        depLabel.setVisible(false);
        destLabel.setVisible(false);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(depLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        add(dep, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        add(destLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        add(dest, gbc);

        // change button
        mode = new JButton("Change mode");
        gbc.gridx = 0;
        gbc.gridy = 6;
        add(mode, gbc);

        // Submit button
        calculateButton = new JButton("Calculate Emissions");
        calculateButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        calculateButton.setBackground(new Color(70, 130, 180)); // Steel blue color
        calculateButton.setForeground(Color.BLACK); // White text
        calculateButton.setToolTipText("Click to calculate the carbon emissions");
        calculateButton.setFocusPainted(false); // Remove focus border


        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        add(calculateButton, gbc);


         // Return to User Info Button 
        returnToUserInfoButton = new JButton("Return to User Info");
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 7;
        add(returnToUserInfoButton, gbc);


        // Label to display result
        resultLabel = new JLabel("Carbon Emission: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        resultLabel.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        add(resultLabel, gbc);
    }
    private List<String> sortItems(Set<String> unsortedItems) {
        List<String> items = new ArrayList<>(unsortedItems);
        Collections.sort(items);
        return items;
    }

    public void reset() {
        carModelDropdown.removeAllItems();
        carYearDropdown.removeAllItems();
        distanceInput.setText("");
        dest.setText("");
        dep.setText("");
        resultLabel.setText("Carbon Emission: ");
    }
}
