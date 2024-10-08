package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel;
    private JButton logoutButton, carEmissionButton, electricityEmissionButton, resetEmissionsButton, statButton, changePic;
    private ImageIcon profilePic;
    public UserView() {
        setupUserInfoUI();
    }

    public static void main(String[] args) {
        JFrame f = new JFrame();
        //f.setDefaultCloseOperation(EXIT_ON_CLOSE);
        f.setLocation(600, 300);
        f.setSize(850, 450);
        UserView u = new UserView();
        f.add(u);
        try {
            ImageIcon i = new ImageIcon("assets/images/defaultPP.png");
            u.setProfilePicture(i);
            u.setLogoutAction(e -> {
                ImageIcon t = new ImageIcon("assets/images/mvp1.png");
                u.setProfilePicture(t);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Start off with login screen
        f.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // (int) (getWidth()/2.3) gives center if dimensiuons dont change
        g.drawImage(profilePic.getImage(), (int) (getWidth()/4), getHeight()/ 10,100, 100, null);
    }

    public void setProfilePicture(ImageIcon p) {
        this.profilePic = p;
        repaint();
    }

    public void setChangePicAction(ActionListener a) {
        changePic.addActionListener(a);
    }

    private void setupUserInfoUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Home Page", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; // Span title across two columns
        add(titleLabel, gbc);

        // Name label
        nameLabel = new JLabel("Name: ");
        gbc.gridy = 1;
        gbc.gridwidth = 1; // Reset gridwidth for other components
        add(nameLabel, gbc);

        // Carbon emission label
        carbonEmissionLabel = new JLabel("Monthly Carbon Emission: ");
        gbc.gridy = 2;
        add(carbonEmissionLabel, gbc);

        // Car emission tracker button
        carEmissionButton = new JButton("Car Emission Tracker");
        gbc.gridy = 3;
        add(carEmissionButton, gbc);

        // Electricity emission tracker button
        electricityEmissionButton = new JButton("Electricity Emission Tracker");
        gbc.gridy = 4;
        add(electricityEmissionButton, gbc);

        // Statistics button
        statButton = new JButton("Statistics");
        gbc.gridy = 5;
        add(statButton, gbc);

        // Reset emissions button (on its own row)
        resetEmissionsButton = new JButton("Reset Emissions");
        gbc.gridy = 6;
        gbc.gridx = 0; // Ensure it starts in the first column
        add(resetEmissionsButton, gbc);

        // Change avatar button (on its own row)
        changePic = new JButton("Change Avatar");
        gbc.gridy = 7;
        gbc.gridx = 0; // Ensure it starts in the first column
        add(changePic, gbc);

        // Logout button (on its own row)
        logoutButton = new JButton("Logout");
        gbc.gridy = 8;
        gbc.gridx = 0; // Ensure it starts in the first column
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
    public void setResetEmissionsAction(ActionListener setResetEmissionsAction){
        resetEmissionsButton.addActionListener(setResetEmissionsAction);
    }

    public void setStatisticsAction(ActionListener statisticAction) {
        statButton.addActionListener(statisticAction);
    }
}
