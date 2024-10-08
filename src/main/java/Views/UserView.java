package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel;
    private JButton logoutButton, carEmissionButton, electricityEmissionButton, flightEmissionButton , resetEmissionsButton, statButton;
    public UserView() {
        setupUserInfoUI();
    }

    private void setupUserInfoUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("User Information", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        nameLabel = new JLabel("Name: ");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(nameLabel, gbc);

        carbonEmissionLabel = new JLabel("Monthly Carbon Emission: ");
        gbc.gridy = 3;
        add(carbonEmissionLabel, gbc);

        carEmissionButton = new JButton("Car Emission Tracker");
        gbc.gridy = 4;
        add(carEmissionButton, gbc);

        electricityEmissionButton = new JButton("Electricity Emission Tracker");
        gbc.gridy = 5;
        add(electricityEmissionButton, gbc);

        flightEmissionButton = new JButton("Flight Emission Tracker");
        gbc.gridy = 6;
        add(flightEmissionButton, gbc);

        statButton = new JButton("Statistics");
        gbc.gridy = 7;
        add(statButton, gbc);

        resetEmissionsButton = new JButton("Reset Emissions");
        gbc.gridy = 8;
        add(resetEmissionsButton, gbc);

        logoutButton = new JButton("Logout");
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        add(logoutButton, gbc);
    }
    public void setUserInfo(String name, double carbonEmission) {
        nameLabel.setText("Welcome: " + name);
        carbonEmissionLabel.setText("Monthly Carbon Emission: " + String.format("%.1f", carbonEmission) + " kg CO2");
    }
    public void setLogoutAction(ActionListener logoutAction) {
        logoutButton.addActionListener(logoutAction);
    }
    public void setCarEmissionAction(ActionListener carEmissionAction) {
        carEmissionButton.addActionListener(carEmissionAction);
    }
    public void setElectricityEmissionAction(ActionListener electricityEmissionAction) {
        electricityEmissionButton.addActionListener(electricityEmissionAction);
    }

    public void setFlightEmissionAction(ActionListener flightEmissionAction) {
        flightEmissionButton.addActionListener(flightEmissionAction);
    }

    public void setResetEmissionsAction(ActionListener setResetEmissionsAction){
        resetEmissionsButton.addActionListener(setResetEmissionsAction);
    }

    public void setStatisticsAction(ActionListener statisticAction) {
        statButton.addActionListener(statisticAction);
    }
}
