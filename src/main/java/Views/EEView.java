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

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.decode(this.topPanelColor));
        returnToUserInfoButton = new JButton("Home");
        returnToUserInfoButton.setForeground(Color.WHITE);
        returnToUserInfoButton.setBackground(Color.decode(this.homeButtonColor));
        returnToUserInfoButton.setPreferredSize(new Dimension(150, 40)); 
        returnToUserInfoButton.setFont(new Font(this.font, Font.BOLD, 16));
        returnToUserInfoButton.setFocusPainted(false); // Remove border around the button, set true if needed
        returnToUserInfoButton.setBorderPainted(false); // Should fix blank issue on mac
        returnToUserInfoButton.setOpaque(true);
        topPanel.add(returnToUserInfoButton);

        add(topPanel, BorderLayout.NORTH);

        // Create a panel for country selection and input
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBackground(Color.decode(this.topPanelColor));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Space between components

        // Country dropdown (sorted alphabetically)
        List<String> sortedCountries = sortItems(countries);
        countryDropdown = new JComboBox<>(sortedCountries.toArray(new String[0]));
        countryDropdown.setToolTipText("Select the country you reside in");
        countryDropdown.setFont(new Font(this.font, Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel countryLabel = new JLabel("Select a country:");
        countryLabel.setFont(new Font(this.font, Font.BOLD, 16));
        inputPanel.add(countryLabel, gbc);
        
        gbc.gridx = 1;
        inputPanel.add(countryDropdown, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel usageLabel = new JLabel("Electrical Usage (kWh):");
        usageLabel.setFont(new Font(this.font, Font.BOLD, 16));
        inputPanel.add(usageLabel, gbc);
        
        gbc.gridx = 1;
        kwhInput = new JTextField(15); // For sizing
        kwhInput.setToolTipText("Enter the electrical usage in kWh (e.g., 100)");
        kwhInput.setFont(new Font(this.font, Font.PLAIN, 16)); 
        inputPanel.add(kwhInput, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        averageCheckBox = new JCheckBox("Get Average Usage for Selected Country");
        averageCheckBox.setFont(new Font(this.font, Font.PLAIN, 16));
        averageCheckBox.setBackground(Color.decode(this.topPanelColor));
        inputPanel.add(averageCheckBox, gbc);


        // Add input panel to the center
        add(inputPanel, BorderLayout.CENTER);

        // Create a panel at the bottom for the calculate button and result display
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.decode(this.bottomPanelColor));
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setPreferredSize(new Dimension(0, 120));

       // Add a border between the top and bottom panel
       bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY)); // Top border


        // Increase button size and add padding
        calculateButton = new JButton("Calculate Emissions");
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setBackground(Color.decode(this.calculateButtonColor));
        calculateButton.setFont(new Font(this.font, Font.BOLD, 16));
        calculateButton.setPreferredSize(new Dimension(250, 40));
        calculateButton.setBorderPainted(false);
        calculateButton.setOpaque(true);
        bottomPanel.add(calculateButton);

        // Create a panel for the result display
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS)); // Stack labels vertically

        // Labels for result display
        resultLabel = new JLabel("Estimated Carbon Emission", SwingConstants.CENTER);
        resultLabel.setFont(new Font(this.font, Font.BOLD, 18));
        resultLabel.setBackground(Color.decode(this.bottomPanelColor));
        resultLabel.setOpaque(true); 
        resultLabel.setMaximumSize(new Dimension(300, 40));
        resultPanel.add(resultLabel);

        resultValueLabel = new JLabel("", SwingConstants.CENTER);
        resultValueLabel.setFont(new Font(this.font, Font.BOLD, 18));
        resultValueLabel.setBackground(Color.decode(this.bottomPanelColor));
        resultValueLabel.setOpaque(true);
        resultValueLabel.setMaximumSize(new Dimension(300, 40));
        resultPanel.add(resultValueLabel);

        // For space between calcbutton and result area
        bottomPanel.add(Box.createHorizontalStrut(40));

        bottomPanel.add(resultPanel);

        // Add the bottom panel to the main panel
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private List<String> sortItems(Set<String> unsortedItems) {
        List<String> items = new ArrayList<>(unsortedItems);
        Collections.sort(items);
        return items;
    }
}
