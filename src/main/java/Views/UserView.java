package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel;
    private JButton logoutButton, transportEmissionButton, electricityEmissionButton, settingsButton, statButton;
    private Image profilePic;
    private JPanel menuPanel;
    private final Font BTN_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private final Font LBL_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private final Dimension BTN_DIM = new Dimension(350,100);


    public UserView() {
        setupUserInfoUI();
    }

    public void setUpMenuButton(JButton button, String btnColorCode, Boolean opacity, String imagePath, String text)
    {
        JPanel btnPanel = new JPanel(new GridBagLayout());
        btnPanel.setBackground(Color.decode("#C4DDB8"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.CENTER;

        ImageIcon icon = new ImageIcon(imagePath);
        button.setIcon(icon);
        button.setText(text);
        button.setBackground(Color.decode(btnColorCode));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(BTN_DIM);
        button.setFont(BTN_FONT);
        btnPanel.setOpaque(opacity);
        btnPanel.add(button, gbc);
        menuPanel.add(btnPanel);
    }

    private void setupUserInfoUI() {
        setBackground(Color.decode("#D7EEC8"));
        setOpaque(true);
        setLayout(new BorderLayout());
        JPanel logOutButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        logOutButtonPanel.setOpaque(false);

        logoutButton = new JButton("Quit");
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
        profilePic = new ImageIcon("assets/images/defaultPP.png").getImage();
        repaint();

        gbc.insets = new Insets(50,10,10,10);
        gbc.gridy = 1;
        nameLabel = new JLabel("Name: ");
        nameLabel.setFont(LBL_FONT);
        userInfoPanel.add(nameLabel, gbc);

        gbc.insets = new Insets(10,10,10,10);

        gbc.gridy = 2;
        carbonEmissionLabel = new JLabel("Total Carbon Emission: ");
        carbonEmissionLabel.setFont(LBL_FONT);
        userInfoPanel.add(carbonEmissionLabel, gbc);
        centerPanel.add(userInfoPanel);

        gbc.gridy = 0;
        gbc.gridx = 0;

        menuPanel = new JPanel(new GridLayout(2,2));
        menuPanel.setOpaque(false);

        transportEmissionButton = new JButton();
        setUpMenuButton(transportEmissionButton,"#74ADBB" ,false, "assets/images/transport.png", "Transportation");


        electricityEmissionButton = new JButton();

        setUpMenuButton(electricityEmissionButton,"#D1DB43" ,false, "assets/images/flash.png", "Electricity");

        statButton = new JButton();
        setUpMenuButton(statButton,"#678552" ,true, "assets/images/statistics.png", "Statistics");

        settingsButton = new JButton();
        setUpMenuButton(settingsButton,"#678552", true,"assets/images/settings.png", "Settings");

        centerPanel.add(menuPanel);

        add(centerPanel, BorderLayout.CENTER);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int height = getHeight();
                int width = getWidth();
                menuPanel.setPreferredSize(new Dimension(width, height/2));
                userInfoPanel.setPreferredSize(new Dimension(width / 2, height));
                menuPanel.revalidate();
                userInfoPanel.revalidate();
                                 }
                             }
        );
    }
    public void setUserInfo(String name, double carbonEmission) {
        nameLabel.setText("Welcome: " + name);
        carbonEmissionLabel.setText("Total Carbon Emission: " + String.format("%.1f", carbonEmission) + " kg CO2");
    }
    public void setLogoutAction(ActionListener logoutAction) {
        logoutButton.addActionListener(logoutAction);
    }
    public void setTransporEmissionAction(ActionListener carEmissionAction) {
        transportEmissionButton.addActionListener(carEmissionAction);
    }
    public void setElectricityEmissionAction(ActionListener electricityEmissionAction) {
        electricityEmissionButton.addActionListener(electricityEmissionAction);
    }

    public void setStatisticsAction(ActionListener statisticAction) {
        statButton.addActionListener(statisticAction);
    }
    public void setSettingsButtonAction(ActionListener statisticAction) {
        settingsButton.addActionListener(statisticAction);
    }

    public void setProfilePicture(ImageIcon icon) {
        profilePic = icon.getImage();
        repaint();
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(profilePic,  (getWidth()/2)-(getWidth()/20), getHeight()/ 11,getWidth()/10, getWidth()/10, null);
    }
}
