package Views;

import POJO.RoundedButton;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.*;


public class CTView extends JPanel {
    private JComboBox<String> carMakeDropdown;
    private JComboBox<String> carModelDropdown;
    private JComboBox<String> carYearDropdown;
    private JTextField distanceInput;
    private JLabel inputLabel;
    private JLabel resultLabel;
    private RoundedButton calculateButton;
    private RoundedButton returnToUserInfoButton;
    private RoundedButton mode;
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
        intMode = 1; // Had a bug where distance was not the first option even when it showed it was.
    }
    public void updateEmission (double value, int distance) {
        resultLabel.setText("Carbon Emission: " + String.format("%.1f", value) + " kg CO2 for " + distance + " km.");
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
        if (distanceInput.isVisible()) {
            return Integer.valueOf(distanceInput.getText().strip());
        }
        return -1;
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
        setBackground(new Color(0xD7EEC8));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Helvetica", Font.BOLD, 18);
        Font dropdownFont = new Font("Helvetica", Font.PLAIN, 16);
        Font buttonFont = new Font("Helvetica", Font.BOLD, 20);
        Font titleFont = new Font("Helvetica", Font.BOLD, 36);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        returnToUserInfoButton = new RoundedButton("Home");
        returnToUserInfoButton.setPreferredSize(new Dimension(120, 40));
        returnToUserInfoButton.setFont(buttonFont);

        JLabel titleLabel = new JLabel("Car Emission Tracker", JLabel.CENTER);
        titleLabel.setFont(titleFont);

        mode = new RoundedButton("Change mode");
        mode.setPreferredSize(new Dimension(200, 40));
        mode.setFont(buttonFont);

        topPanel.add(returnToUserInfoButton, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);
        topPanel.add(mode, BorderLayout.EAST);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        add(topPanel, gbc);

        // Add space below the top panel
        gbc.gridy = 1;
        gbc.weighty = 0.1;
        add(new JLabel(), gbc);

        List<String> sortedMakes = sortItems(makes);
        carMakeDropdown = new JComboBox<>(sortedMakes.toArray(new String[0]));
        carMakeDropdown.setPreferredSize(new Dimension(250, 30));
        carMakeDropdown.setFont(dropdownFont);

        JLabel carMakeLabel = new JLabel("Car make:");
        carMakeLabel.setFont(labelFont);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false); // To make it transparent
        GridBagConstraints mainPanelGbc = new GridBagConstraints();
        mainPanelGbc.insets = new Insets(10, 10, 10, 10); // Spacing between labels and dropdowns.
        mainPanelGbc.fill = GridBagConstraints.HORIZONTAL;

        // Add Car Make Label and Dropdown
        mainPanelGbc.gridx = 0;
        mainPanelGbc.gridy = 0;
        mainPanel.add(carMakeLabel, mainPanelGbc);

        mainPanelGbc.gridx = 1;
        mainPanelGbc.gridy = 0;
        mainPanel.add(carMakeDropdown, mainPanelGbc);

        // Car Model Dropdown
        carModelDropdown = new JComboBox<>();
        carModelDropdown.setPreferredSize(new Dimension(250, 30));
        carModelDropdown.setFont(dropdownFont);
        JLabel carModelLabel = new JLabel("Car model:");
        carModelLabel.setFont(labelFont);

        // Add Car Model Label and Dropdown
        mainPanelGbc.gridx = 0;
        mainPanelGbc.gridy = 1;
        mainPanel.add(carModelLabel, mainPanelGbc);

        mainPanelGbc.gridx = 1;
        mainPanelGbc.gridy = 1;
        mainPanel.add(carModelDropdown, mainPanelGbc);

        // Car Year Dropdown
        carYearDropdown = new JComboBox<>();
        carYearDropdown.setPreferredSize(new Dimension(250, 30));
        carYearDropdown.setFont(dropdownFont);
        JLabel carYearLabel = new JLabel("Model year:       "); // Don't remove, fixes ui issue.
        carYearLabel.setFont(labelFont);

        // Add Car Year Label
        mainPanelGbc.gridx = 0;
        mainPanelGbc.gridy = 2;
        mainPanel.add(carYearLabel, mainPanelGbc);

        // Add Car Year dropdown
        mainPanelGbc.gridx = 1;
        mainPanelGbc.gridy = 2;
        mainPanel.add(carYearDropdown, mainPanelGbc);

        // Distance Input
        distanceInput = new JTextField();
        distanceInput.setPreferredSize(new Dimension(250, 30));
        distanceInput.setFont(dropdownFont);
        inputLabel = new JLabel("Distance(km):");
        inputLabel.setFont(labelFont);

        // Add Distance Input Label and Field
        mainPanelGbc.gridx = 0;
        mainPanelGbc.gridy = 3;
        mainPanel.add(inputLabel, mainPanelGbc);

        // Add Distance Input Field
        mainPanelGbc.gridx = 1;
        mainPanelGbc.gridy = 3;
        mainPanel.add(distanceInput, mainPanelGbc);

        // Departure and destination
        dep = new JTextField();
        dest = new JTextField();
        dep.setPreferredSize(new Dimension(250, 30));
        dest.setPreferredSize(new Dimension(250, 30));
        depLabel = new JLabel("Departure");
        destLabel = new JLabel("Destination");
        dep.setToolTipText("Enter departure");
        dest.setToolTipText("Enter destination");

        dep.setVisible(false);
        dest.setVisible(false);
        depLabel.setVisible(false);
        destLabel.setVisible(false);

        depLabel.setFont(labelFont);
        destLabel.setFont(labelFont);

        // Add Departure Label and Field
        mainPanelGbc.gridx = 0;
        mainPanelGbc.gridy = 3;
        mainPanel.add(depLabel, mainPanelGbc);

        mainPanelGbc.gridx = 1;
        mainPanelGbc.gridy = 3;
        mainPanel.add(dep, mainPanelGbc);

        // Add Destination Label and Field
        mainPanelGbc.gridx = 0;
        mainPanelGbc.gridy = 4;
        mainPanel.add(destLabel, mainPanelGbc);

        mainPanelGbc.gridx = 1;
        mainPanelGbc.gridy = 4;
        mainPanel.add(dest, mainPanelGbc);

        // Spacing between the main contents and bottom panel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        add(mainPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 3;
        gbc.weighty = 1;
        add(new JLabel(), gbc);

        // Bottom panel setup
        JPanel bottomSection = new JPanel(new GridBagLayout());
        bottomSection.setBackground(new Color(0xC4DDB8));
        gbc.weighty = 0.3;
        gbc.fill = GridBagConstraints.BOTH;

        GridBagConstraints bottomGbc = new GridBagConstraints();
        bottomGbc.insets = new Insets(10, 10, 10, 10);
        bottomGbc.fill = GridBagConstraints.HORIZONTAL;
        bottomGbc.weightx = 1;
        bottomGbc.weighty = 0;

        calculateButton = new RoundedButton("Calculate Emission");
        calculateButton.setFont(titleFont);
        calculateButton.setPreferredSize(new Dimension(250, 100)); // Increase height to 80
        bottomGbc.gridx = 0;
        bottomGbc.gridy = 0;
        bottomGbc.gridwidth = 1;
        bottomGbc.anchor = GridBagConstraints.WEST;
        bottomSection.add(calculateButton, bottomGbc);

        resultLabel = new JLabel("Estimated Carbon Emission: 0 kg CO2", SwingConstants.CENTER);
        resultLabel.setFont(titleFont);
        bottomGbc.gridx = 1;
        bottomGbc.gridy = 0;
        bottomGbc.gridwidth = 2;
        bottomGbc.anchor = GridBagConstraints.CENTER;
        bottomSection.add(resultLabel, bottomGbc);

        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;
        add(bottomSection, gbc);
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
