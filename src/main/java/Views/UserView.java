package Views;

import POJO.RoundedButton;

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

    public void setUpMenuButton(JButton button, String imagePath, boolean opacityPanel)
    {
        JPanel btnPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.CENTER;
        btnPanel.setBackground(Color.decode("#C4DDB8"));
        btnPanel.setOpaque(opacityPanel);
        ImageIcon icon = new ImageIcon(imagePath);
        button.setIcon(icon);
        button.setBorderPainted(false);
        button.setPreferredSize(BTN_DIM);
        button.setFont(BTN_FONT);
        btnPanel.add(button, gbc);
        menuPanel.add(btnPanel);
    }

    private void setupUserInfoUI() {
        setBackground(Color.decode("#D7EEC8"));
        setOpaque(true);
        setLayout(new BorderLayout());
        JPanel logOutButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        logOutButtonPanel.setOpaque(false);

        logoutButton = new RoundedButton("Quit");
        logoutButton.setPreferredSize(new Dimension(100, 50));
        logoutButton.setFont(new Font("Helvetica", Font.PLAIN, 20));
        logOutButtonPanel.add(logoutButton);
        add(logOutButtonPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setOpaque(false);

        JPanel userInfoPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.NONE; // Change to NONE for centering
        gbc.insets = new Insets(10, 10, 10, 10);
        userInfoPanel.setOpaque(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Allow horizontal expansion
        gbc.weighty = 1.0; // Allow vertical expansion
        gbc.anchor = GridBagConstraints.CENTER; // Center the component
        profilePicIcon = new ImageIcon("assets/images/defaultPP.png");
        profilePictureLabel = new JLabel(profilePicIcon); // Ensure the image is set
        profilePictureLabel.setPreferredSize(new Dimension(300, 300));
        userInfoPanel.add(profilePictureLabel, gbc);

        gbc.insets = new Insets(50, 10, 10, 10);
        gbc.gridy = 1;
        nameLabel = new JLabel("Name: ");
        nameLabel.setFont(LBL_FONT);
        userInfoPanel.add(nameLabel, gbc);

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridy = 2;
        carbonEmissionLabel = new JLabel("Total Carbon Emission: ");
        carbonEmissionLabel.setFont(LBL_FONT);
        userInfoPanel.add(carbonEmissionLabel, gbc);
        centerPanel.add(userInfoPanel);

        gbc.gridy = 0;
        gbc.gridx = 0;

        menuPanel = new JPanel(new GridLayout(2, 2));
        menuPanel.setOpaque(false);

        transportEmissionButton = new RoundedButton("Transportation", 0x74ADBB);
        setUpMenuButton(transportEmissionButton, "assets/images/transport.png",false);

        electricityEmissionButton = new RoundedButton("Electricity", 0xD1DB43);
        setUpMenuButton(electricityEmissionButton, "assets/images/flash.png",false);

        statButton = new RoundedButton("Statistics");
        setUpMenuButton(statButton, "assets/images/statistics.png",true);

        settingsButton = new RoundedButton("Settings");
        setUpMenuButton(settingsButton, "assets/images/settings.png",true);

        centerPanel.add(menuPanel);
        add(centerPanel, BorderLayout.CENTER);

        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int height = getHeight();
                int width = getWidth();
                int side;
                profilePictureLabel.setPreferredSize(new Dimension(width, height));
                if (height >= width) {
                    side = width / 4;
                } else {
                    side = height / 4;
                }
                setSizeProfilePictureLabel(side);
                profilePictureLabel.revalidate();
                carbonEmissionLabel.setFont(new Font("LBL_FONT", Font.PLAIN, height/25));
                nameLabel.setFont(new Font("Helvetica", Font.PLAIN, height/30));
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
