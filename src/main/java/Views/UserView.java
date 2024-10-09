package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel;
    private JButton logoutButton, carEmissionButton, electricityEmissionButton, settingsButton, statButton;
    private Image profilePic;
    private final Font BTN_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private final Font LBL_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private final Dimension BTN_DIM = new Dimension(350,100);


    public UserView() {
        setupUserInfoUI();
    }

    private void setupUserInfoUI() {
        setBackground(Color.decode("#D7EEC8"));
        setOpaque(true);
        setLayout(new BorderLayout());
        JPanel logOutButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        logOutButtonPanel.setOpaque(false);

        logoutButton = new JButton("Home");
        logoutButton.setFont(new Font("Helvetica", Font.PLAIN, 20));
        logoutButton.setBackground(Color.decode("#678552"));
        logoutButton.setOpaque(true);
        logoutButton.setBorderPainted(false);
        logoutButton.setPreferredSize(new Dimension(100, 50));

        logOutButtonPanel.add(logoutButton);
        add(logOutButtonPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2,1));
        centerPanel.setOpaque(false);

        JPanel userInfoPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10,10,10,10);
        userInfoPanel.setOpaque(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        profilePic = new ImageIcon("assets/images/defaultProfilePic.png").getImage();
        repaint();

        gbc.gridy = 1;
        nameLabel = new JLabel("Name: ");
        nameLabel.setFont(LBL_FONT);
        userInfoPanel.add(nameLabel, gbc);

        gbc.gridy = 2;
        carbonEmissionLabel = new JLabel("Monthly Carbon Emission: ");
        carbonEmissionLabel.setFont(LBL_FONT);
        userInfoPanel.add(carbonEmissionLabel, gbc);

        centerPanel.add(userInfoPanel);

        JPanel menuPanel = new JPanel(new GridLayout(2,2));
        menuPanel.setOpaque(false);

        JPanel carPanel = new JPanel(new GridBagLayout());
        gbc.gridy = 0;
        ImageIcon car = new ImageIcon("assets/images/car.png");
        carEmissionButton = new JButton("Car",car);
        carEmissionButton.setBackground(Color.decode("#74ADBB"));
        carEmissionButton.setOpaque(true);
        carEmissionButton.setBorderPainted(false);
        carEmissionButton.setPreferredSize(BTN_DIM);
        carEmissionButton.setFont(BTN_FONT);
        carPanel.setOpaque(false);
        carPanel.add(carEmissionButton, gbc);
        menuPanel.add(carPanel);


        JPanel elPanel = new JPanel(new GridBagLayout());

        ImageIcon electricity = new ImageIcon("assets/images/flash.png");
        electricityEmissionButton = new JButton("Electricity", electricity);
        electricityEmissionButton.setBackground(Color.decode("#D1DB43"));
        electricityEmissionButton.setOpaque(true);
        electricityEmissionButton.setBorderPainted(false);
        electricityEmissionButton.setPreferredSize(BTN_DIM);
        electricityEmissionButton.setFont(BTN_FONT);
        elPanel.setOpaque(false);
        elPanel.add(electricityEmissionButton, gbc);
        menuPanel.add(elPanel);


        JPanel statPanel = new JPanel(new GridBagLayout());

        ImageIcon stat = new ImageIcon("assets/images/statistics.png");
        statButton = new JButton("Statistics",stat);
        statButton.setBackground(Color.decode("#678552"));
        statButton.setOpaque(true);
        statButton.setBorderPainted(false);
        statButton.setPreferredSize(BTN_DIM);
        statButton.setFont(BTN_FONT);
        statPanel.setBackground(Color.decode("#C4DDB8"));
        statPanel.add(statButton, gbc);
        menuPanel.add(statPanel);


        JPanel settingsPanel = new JPanel(new GridBagLayout());

        ImageIcon settings = new ImageIcon("assets/images/settings.png");
        settingsButton = new JButton("Settings",settings);
        settingsButton.setBackground(Color.decode("#678552"));
        settingsButton.setOpaque(true);
        settingsButton.setBorderPainted(false);
        settingsButton.setPreferredSize(BTN_DIM);
        settingsButton.setFont(BTN_FONT);
        settingsPanel.setBackground(Color.decode("#C4DDB8"));
        settingsPanel.add(settingsButton,gbc);
        menuPanel.add(settingsPanel);

        centerPanel.add(menuPanel);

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
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(profilePic,  (getWidth()/2)-(getWidth()/20), getHeight()/ 11,getWidth()/10, getWidth()/10, null);
    }
}
