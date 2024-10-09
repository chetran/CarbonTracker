package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.*;


public class EEView extends JPanel {
    private JComboBox<String> countryDropdown;
    private JTextField kwhInput;
    private JButton calculateButton;
    private JButton returnToUserInfoButton;
    private JCheckBox averageCheckBox;

    // Result display
    private JLabel resultLabel;         
    private JLabel resultValueLabel;

    // Title Label
    private JLabel titleLabel;

    // Panel Colors
    private String topPanelColor;
    private String bottomPanelColor;

    // Button Colors
    private String homeButtonColor;
    private String calculateButtonColor;

    private String font;

    public EEView(Set<String> countries) {
        setupUI(countries);
    }

    private void setPanelColors(String topColor, String bottomColor){
        this.topPanelColor = topColor;
        this.bottomPanelColor = bottomColor;
    }

    private void setButtonColors(String homeColor, String calculateColor){
        this.homeButtonColor = homeColor;
        this.calculateButtonColor = calculateColor;        
    }

    private void setFonts(String font){
        this.font = font;
    }

    public void updateEmission(double value) {
        resultValueLabel.setText(String.format("%.1f kg CO2", value));
    }

    public void setCalcAction(ActionListener a) {
        calculateButton.addActionListener(a);
    }

    public void setReturnToUserInfoAction(ActionListener action) {
        returnToUserInfoButton.addActionListener(action);
    }

    public void setAverageAction(ActionListener action) {
        averageCheckBox.addActionListener(action);
    }

    public void reset() {
        kwhInput.setText("");
        resultLabel.setText("Estimated Carbon Emission");
        resultValueLabel.setText("");
        averageCheckBox.setSelected(false);
    }

    public String getSelectedCountry() {
        Object country = countryDropdown.getSelectedItem();
        return country != null ? country.toString() : null;
    }

    public double getKWH() {
        return Double.valueOf(kwhInput.getText().strip());
    }

    public void setKwhInput(double value) {
        kwhInput.setText(String.format(Locale.US, "%.1f", value));
    }

    private void setupUI(Set<String> countries) {
        setLayout(new BorderLayout());

        setPanelColors("#D7EEC8", "#C4DDB8");
        setButtonColors("#678552", "#678552");
        setFonts("Arial");

        // Create top panel for home button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.decode(this.topPanelColor));
        returnToUserInfoButton = new JButton("Home");
        returnToUserInfoButton.setForeground(Color.WHITE);
        returnToUserInfoButton.setBackground(Color.decode(this.homeButtonColor));
        returnToUserInfoButton.setPreferredSize(new Dimension(200, 60));
        returnToUserInfoButton.setFont(new Font(this.font, Font.BOLD, 24));
        returnToUserInfoButton.setFocusPainted(false);
        returnToUserInfoButton.setBorderPainted(false);
        returnToUserInfoButton.setOpaque(true);
        topPanel.add(returnToUserInfoButton);
        add(topPanel, BorderLayout.NORTH);

        // Create a panel for country selection and input
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBackground(Color.decode(this.topPanelColor));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        // Add title above the inputPanel
        titleLabel = new JLabel("Estimate Electrical Carbon Emission", SwingConstants.LEFT);
        titleLabel.setFont(new Font(this.font, Font.BOLD, 36));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(40, 20, 20, 0);
        inputPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(20, 20, 20, 20);

        List<String> sortedCountries = sortItems(countries);
        countryDropdown = new JComboBox<>(sortedCountries.toArray(new String[0]));
        countryDropdown.setToolTipText("Select the country you reside in");
        countryDropdown.setFont(new Font(this.font, Font.PLAIN, 20));

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel countryLabel = new JLabel("Select a country:");
        countryLabel.setFont(new Font(this.font, Font.BOLD, 24));
        inputPanel.add(countryLabel, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        countryDropdown.setPreferredSize(new Dimension(300, 40));
        inputPanel.add(countryDropdown, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel usageLabel = new JLabel("Electrical Usage (kWh):");
        usageLabel.setFont(new Font(this.font, Font.BOLD, 24));
        inputPanel.add(usageLabel, gbc);

        gbc.gridx = 1;
        kwhInput = new JTextField(20);
        kwhInput.setToolTipText("Enter the electrical usage in kWh (e.g., 100)");
        kwhInput.setFont(new Font(this.font, Font.PLAIN, 20));
        kwhInput.setPreferredSize(new Dimension(300, 40));
        inputPanel.add(kwhInput, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        averageCheckBox = new JCheckBox("Get Average Usage for Selected Country");
        averageCheckBox.setFont(new Font(this.font, Font.PLAIN, 20));
        averageCheckBox.setBackground(Color.decode(this.topPanelColor));
        inputPanel.add(averageCheckBox, gbc);

        add(inputPanel, BorderLayout.CENTER);

        // Create bottom panel using FlowLayout for alignment and control of gaps
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.decode(this.bottomPanelColor));

        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 30)); // 30px horizontal and vertical gaps

        calculateButton = new JButton("Calculate Emissions");
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setBackground(Color.decode(this.calculateButtonColor));
        calculateButton.setFont(new Font(this.font, Font.BOLD, 24)); 
        calculateButton.setPreferredSize(new Dimension(300, 60));
        calculateButton.setBorderPainted(false);
        calculateButton.setOpaque(true);
        bottomPanel.add(calculateButton);

        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBackground(Color.decode(this.bottomPanelColor));

        resultLabel = new JLabel("Estimated Carbon Emission", SwingConstants.LEFT);
        resultLabel.setFont(new Font(this.font, Font.BOLD, 24));
        resultLabel.setOpaque(true);
        resultLabel.setBackground(Color.decode(this.bottomPanelColor));
        resultLabel.setMaximumSize(new Dimension(400, 50)); 
        resultPanel.add(resultLabel);

        resultValueLabel = new JLabel("", SwingConstants.LEFT);
        resultValueLabel.setFont(new Font(this.font, Font.BOLD, 24)); 
        resultValueLabel.setOpaque(true);
        resultValueLabel.setBackground(Color.decode(this.bottomPanelColor));
        resultValueLabel.setMaximumSize(new Dimension(400, 50)); 
        resultPanel.add(resultValueLabel);

        bottomPanel.add(resultPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        // Dynamically adjust the layout when resized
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
}
