package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserView extends JPanel {
    private JLabel nameLabel, carbonEmissionLabel, profilePictureLabel;
    private JButton logoutButton, transportEmissionButton, electricityEmissionButton, settingsButton, statButton;
    private ImageIcon profilePicIcon;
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

        logoutButton = new JButton("Out");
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
        profilePicIcon = new ImageIcon("assets/images/defaultPP.png");
        profilePictureLabel = new JLabel();
        profilePictureLabel.setPreferredSize(new Dimension(300,300));
        userInfoPanel.add(profilePictureLabel,gbc);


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
                int side;
                profilePictureLabel.setPreferredSize(new Dimension(width/4,height/4));
                if(height>= width)
                {
                    side = width/4;
                }
                else {
                    side = height/4;
                }
                setSizeProfilePictureLabel(side);
                profilePictureLabel.revalidate();
            }
        });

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

    public void setProfilePictureLabel(ImageIcon imageFile) {
        // Get the image from the ImageIcon
        Image img = imageFile.getImage();

        // Resize the image to fit in the label
        Image scaledImg = img.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        profilePicIcon = new ImageIcon(scaledImg);

        // Set the scaled image as the new ImageIcon for the label
        profilePictureLabel.setIcon(profilePicIcon);
    }
    public void setSizeProfilePictureLabel(int side)
    {
        Image scaledProfileImage = profilePicIcon.getImage().getScaledInstance(side,side, Image.SCALE_SMOOTH);
        profilePictureLabel.setIcon(new ImageIcon(scaledProfileImage));
    }

}
