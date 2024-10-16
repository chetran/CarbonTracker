package Views;

import POJO.RoundedButton;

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
    private JLabel resultValueLabel;
    private RoundedButton calculateButton;
    private RoundedButton returnToUserInfoButton;
    private RoundedButton modeButton;
    private int intMode;
    private JTextField dep;
    private JLabel depLabel;
    private JLabel destLabel;
    private JTextField dest;

    private List<String> carmakes;

    // Colors and font
    private String topPanelColor;
    private String bottomPanelColor;
    private String font;

    public CTView(Set<String> makes) {
        setSize(800, 400);
        setupUI(makes);
    }

    private void setColorsAndFonts(String topColor, String bottomColor, String font){
        this.topPanelColor = topColor;
        this.bottomPanelColor = bottomColor;
        this.font = font;
    }

    public void updateEmission(double value, int distance) {
        resultLabel.setText("Estimated Carbon Emission");
        resultValueLabel.setText(String.format("%.1f kg CO2", value));
    }

    public void setMakeDropdownAction(ActionListener a) {
        carMakeDropdown.addActionListener(a);
    }

    public void setModelDropdownAction(ActionListener a) {
        carModelDropdown.addActionListener(a);
    }

    public void setCalcAction(ActionListener a) {
        calculateButton.addActionListener(a);
    }

    public void setReturnToUserInfoAction(ActionListener action) {
        returnToUserInfoButton.addActionListener(action);
    }

    public String getSelectedMake() {
        return carMakeDropdown.getSelectedItem() != null ? carMakeDropdown.getSelectedItem().toString() : null;
    }

    public String getSelectedModel() {
        return carModelDropdown.getSelectedItem() != null ? carModelDropdown.getSelectedItem().toString() : null;
    }

    public String getSelectedYear() {
        return carYearDropdown.getSelectedItem() != null ? carYearDropdown.getSelectedItem().toString() : null;
    }

    public int getDistance() {
        return distanceInput.isVisible() ? Integer.parseInt(distanceInput.getText().strip()) : -1;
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
        modeButton.addActionListener(action);
    }

    public String getDep() {
        return dep.getText().strip();
    }

    public String getDest() {
        return dest.getText().strip();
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
        
        // Change colors and font used in the UI
        setColorsAndFonts("#D7EEC8", "#C4DDB8", "Helvetica");
        
        this.intMode = 1;
        
        setLayout(new BorderLayout());

        // Top Panel with Return Button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.decode(topPanelColor));
        returnToUserInfoButton = new RoundedButton("Home");
        returnToUserInfoButton.setFont(new Font(font, Font.PLAIN, 24));
        returnToUserInfoButton.setPreferredSize(new Dimension(100, 50));
        topPanel.add(returnToUserInfoButton);
        add(topPanel, BorderLayout.NORTH);

        // Input Panel similar to EEView
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.decode(topPanelColor));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Car Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font(font, Font.BOLD, 36));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 20, 10);
        inputPanel.add(titleLabel, gbc);

        // Car Make
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 10, 10);
        JLabel carMakeLabel = new JLabel("Select Car Make:");
        carMakeLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(carMakeLabel, gbc);

        carMakeDropdown = new JComboBox<>(sortItems(makes).toArray(new String[0]));
        carMakeDropdown.setFont(new Font(font, Font.PLAIN, 20));
        gbc.gridx = 1;
        inputPanel.add(carMakeDropdown, gbc);

        // Car Model
        JLabel carModelLabel = new JLabel("Select Car Model:");
        carModelLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(carModelLabel, gbc);

        carModelDropdown = new JComboBox<>();
        carModelDropdown.setFont(new Font(font, Font.PLAIN, 20));
        gbc.gridx = 1;
        inputPanel.add(carModelDropdown, gbc);

        // Car Year
        JLabel carYearLabel = new JLabel("Select Model Year:");
        carYearLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(carYearLabel, gbc);

        carYearDropdown = new JComboBox<>();
        carYearDropdown.setFont(new Font(font, Font.PLAIN, 20));
        gbc.gridx = 1;
        inputPanel.add(carYearDropdown, gbc);

        // Distance Input
        inputLabel = new JLabel("Distance Traveled (km):");
        inputLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 4;
        inputPanel.add(inputLabel, gbc);

        distanceInput = new JTextField();
        distanceInput.setFont(new Font(font, Font.PLAIN, 20));
        gbc.gridx = 1;
        inputPanel.add(distanceInput, gbc);

        // Departure and Destination Fields (Invisible by default)
        depLabel = new JLabel("Departure:");
        destLabel = new JLabel("Destination:");
        depLabel.setFont(new Font(this.font, Font.BOLD, 24));
        destLabel.setFont(new Font(this.font, Font.BOLD, 24));

        dep = new JTextField();
        dest = new JTextField();
        dep.setFont(new Font(font, Font.PLAIN, 20));
        dest.setFont(new Font(font, Font.PLAIN, 20));

        dep.setVisible(false);
        dest.setVisible(false);
        depLabel.setVisible(false);
        destLabel.setVisible(false);

        gbc.gridy = 5;
        gbc.gridx = 0;
        inputPanel.add(depLabel, gbc);
        gbc.gridx = 1;
        inputPanel.add(dep, gbc);
        gbc.gridy = 6;
        gbc.gridx = 0;
        inputPanel.add(destLabel, gbc);
        gbc.gridx = 1;
        inputPanel.add(dest, gbc);

        // Mode Button
        modeButton = new RoundedButton("Change Mode");
        modeButton.setFont(new Font(font, Font.PLAIN, 24));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        inputPanel.add(modeButton, gbc);

        add(inputPanel, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        bottomPanel.setBackground(Color.decode(bottomPanelColor));

        // Calculate Button
        calculateButton = new RoundedButton("Calculate Emissions");
        calculateButton.setFont(new Font(font, Font.PLAIN, 24));
        calculateButton.setPreferredSize(new Dimension(300, 60));  // Increased height
        bottomPanel.add(calculateButton);

        // Result Panel
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBackground(Color.decode(bottomPanelColor));

        // Label for constant text when displaying results
        resultLabel = new JLabel("Estimated Carbon Emission", SwingConstants.LEFT);
        resultLabel.setFont(new Font(font, Font.BOLD, 24));
        resultLabel.setOpaque(true);
        resultLabel.setBackground(Color.decode(bottomPanelColor));
        resultLabel.setPreferredSize(new Dimension(400, 30));
        resultPanel.add(resultLabel);

        // Label for the result value
        resultValueLabel = new JLabel("", SwingConstants.LEFT);
        resultValueLabel.setFont(new Font(font, Font.BOLD, 24));
        resultValueLabel.setOpaque(true);
        resultValueLabel.setBackground(Color.decode(bottomPanelColor));
        resultValueLabel.setPreferredSize(new Dimension(400, 30));
        resultPanel.add(resultValueLabel);

        bottomPanel.add(resultPanel);
        add(bottomPanel, BorderLayout.SOUTH);

        // Add dynamic resizing for bottom panel (1/4 of window height) same as in EEView
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int height = getHeight();
                bottomPanel.setPreferredSize(new Dimension(0, height / 4));
                bottomPanel.revalidate();
            }
        });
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
        dep.setText("");
        dest.setText("");
        resultLabel.setText("Estimated Carbon Emission");
        resultValueLabel.setText("");
    }
}
