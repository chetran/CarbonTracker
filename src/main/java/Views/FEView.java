package Views;

import ApiManager.AirportIATASearch.AirportMatch;
import POJO.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class FEView extends JPanel {
    private JLabel resultLabel;
    private RoundedButton calculateButton;
    private RoundedButton returnToUserInfoButton;
    private JTextField iataCodeFinder;
    private JTextField iataCodeInput1;
    private JTextField iataCodeInput2;
    private JList<String> iataCodeList;
    private DefaultListModel<String> listModel;

    public FEView() {
        setPreferredSize(new Dimension(800, 400));
        setupUI();
    }

    public void updateEmission(double value) {
        resultLabel.setText("Carbon Emission: " + String.format("%.1f", value) + " kg CO2.");
    }
    public void updateIataList(List<AirportMatch> list) {
        listModel.clear();
        for (AirportMatch match : list) {
            listModel.addElement(match.getAirportName() + " IATA: " + match.getIataCode());
        }
    }

    public void setCalcAction(ActionListener listener) {
        calculateButton.addActionListener(listener);
    }

    public void setReturnToUserInfoAction(ActionListener listener) {
        returnToUserInfoButton.addActionListener(listener);
    }

    public void setIataCodeFinderAction(ActionListener listener) {
        iataCodeFinder.addActionListener(listener);
    }

    public String getIataCodeFinder() {
        return iataCodeFinder.getText();
    }

    public String getIataCodeInput1() {
        return iataCodeInput1.getText();
    }

    public String getIataCodeInput2() {
        return iataCodeInput2.getText();
    }

    
    public void reset() {
        resultLabel.setText("Carbon Emission: ");
    }

    private void setupUI() {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); 
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Flight Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(34, 139, 250)); 
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        add(titleLabel, gbc);

        // IATA Code Finder
        gbc.gridwidth = 1;
        iataCodeFinder = new JTextField();
        iataCodeFinder.setToolTipText("Enter any airports or cities to find the IATA code");

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("IATA Code Finder:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(iataCodeFinder, gbc);

        // List to display possible IATA codes
        listModel = new DefaultListModel<>();
        iataCodeList = new JList<>(listModel);
        JScrollPane listScrollPane = new JScrollPane(iataCodeList);
        listScrollPane.setPreferredSize(new Dimension(600, 100)); // Adjusted height to fit the panel

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        gbc.gridheight = 2;
        add(listScrollPane, gbc);

        // IATA Code Input 1
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        iataCodeInput1 = new JTextField();
        iataCodeInput1.setToolTipText("Enter the departure IATA code");
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Departure IATA Code:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(iataCodeInput1, gbc);

        // IATA Code Input 2
        gbc.gridwidth = 1;
        iataCodeInput2 = new JTextField();
        iataCodeInput2.setToolTipText("Enter the arrival IATA code");

        gbc.gridx = 0;
        gbc.gridy = 5;
        add(new JLabel("Arrival IATA Code:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(iataCodeInput2, gbc);

        // Submit button
        calculateButton = new RoundedButton("Calculate Emissions");
        calculateButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        calculateButton.setBackground(new Color(70, 130, 180)); // Steel blue color
        calculateButton.setForeground(Color.BLACK); // White text
        calculateButton.setToolTipText("Click to calculate the flight carbon emissions");
        calculateButton.setFocusPainted(false); // Remove focus border

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 6;
        add(calculateButton, gbc);

        // Return to User Info Button 
        returnToUserInfoButton = new RoundedButton("Return to User Info");
        gbc.gridx = 1;
        gbc.gridy = 6;
        add(returnToUserInfoButton, gbc);

        // Label to display result
        resultLabel = new JLabel("Carbon Emission: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        resultLabel.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 3;
        add(resultLabel, gbc);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("FEView Test");
        FEView view = new FEView();
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
