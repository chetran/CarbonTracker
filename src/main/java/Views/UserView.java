package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel;
    private JButton logoutButton, carEmissionButton, electricityEmissionButton;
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

        logoutButton = new JButton("Logout");
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        add(logoutButton, gbc);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the GIF
        //ImageIcon
        ImageIcon whale = new ImageIcon("assets/images/gifs/whale.gif");
        //g.drawImage(whale.getImage(), 0, (int) (getHeight() * 0.5), (int) (getWidth()*0.5) , (int) (getHeight() * 0.5), this);
        g.drawImage(whale.getImage(), (int) (getWidth()*0.8) , (int) (getHeight() * 0.8), (int) (getWidth()*0.2) , (int) (getHeight() * 0.2), this);
    }

    public void setUserInfo(String name, int carbonEmission) {
        nameLabel.setText("Welcome: " + name);
        carbonEmissionLabel.setText("Monthly Carbon Emission: " + carbonEmission + "g CO2");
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
}
