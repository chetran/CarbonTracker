package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel;
    private JButton logoutButton, carEmissionButton, electricityEmissionButton, settingsButton, statButton;
    private final Font BTN_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private final Dimension BTN_DIM = new Dimension(350,100);


    public UserView() {
        setupUserInfoUI();
    }

    private void setupUserInfoUI() {
        setBackground(Color.decode("#D7EEC8"));
        setLayout(new BorderLayout());
        JPanel logOutButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        logoutButton = new JButton("Home");
        logoutButton.setFont(new Font("Helvetica", Font.PLAIN, 20));
        logoutButton.setBackground(Color.decode("#678552"));
        logoutButton.setOpaque(false);
        logoutButton.setPreferredSize(new Dimension(100, 50));

        logOutButtonPanel.add(logoutButton);
        add(logOutButtonPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());

        JPanel userInfoPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.VERTICAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        nameLabel = new JLabel("Name: ");
        userInfoPanel.add(nameLabel, gbc);

        carbonEmissionLabel = new JLabel("Monthly Carbon Emission: ");
        gbc.gridy = 1;
        userInfoPanel.add(carbonEmissionLabel, gbc);

        gbc.gridy = 0;

        centerPanel.add(userInfoPanel,gbc);

        JPanel menuPanel = new JPanel(new GridBagLayout());
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        ImageIcon car = new ImageIcon("assets/images/car.png");
        carEmissionButton = new JButton("Car",car);
        carEmissionButton.setBackground(Color.decode("#74ADBB"));
        carEmissionButton.setOpaque(true);
        carEmissionButton.setSize(BTN_DIM);
        carEmissionButton.setFont(BTN_FONT);
        menuPanel.add(carEmissionButton, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.NORTHEAST;

        ImageIcon electricity = new ImageIcon("assets/images/flash.png");
        electricityEmissionButton = new JButton("Electricity", electricity);
        electricityEmissionButton.setBackground(Color.decode("#D1DB43"));
        electricityEmissionButton.setOpaque(true);
        electricityEmissionButton.setSize(BTN_DIM);
        electricityEmissionButton.setFont(BTN_FONT);
        menuPanel.add(electricityEmissionButton, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        ImageIcon stat = new ImageIcon("assets/images/statistics.png");
        statButton = new JButton("Statistics",stat);
        statButton.setBackground(Color.decode("#678552"));
        statButton.setOpaque(true);
        statButton.setSize(BTN_DIM);
        statButton.setFont(BTN_FONT);

        menuPanel.add(statButton, gbc);
        gbc.gridy = 1;
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        ImageIcon settings = new ImageIcon("assets/images/settings.png");
        settingsButton = new JButton("Settings",settings);
        settingsButton.setBackground(Color.decode("#678552"));
        settingsButton.setOpaque(true);
        settingsButton.setSize(BTN_DIM);
        settingsButton.setFont(BTN_FONT);
        menuPanel.add(settingsButton, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.VERTICAL;
        centerPanel.add(menuPanel, gbc);
        add(centerPanel, BorderLayout.CENTER);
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

    public void setStatisticsAction(ActionListener statisticAction) {
        statButton.addActionListener(statisticAction);
    }
}
