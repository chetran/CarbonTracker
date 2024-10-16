package Views;

import Models.PictureSelector;
import POJO.RoundedButton;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class RegisterView extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private RoundedButton registerButton;
    private RoundedButton goBackButton;
    private RoundedButton profilePictureButton;
    private JLabel profilePictureLabel;
    private JLabel profilePicturePreview;
    private File selectedProfilePicture;

    public RegisterView() {
        setup();
    }

    public void setRegisterAction(ActionListener a) {
        registerButton.addActionListener(a);
    }

    public void setGoBackAction(ActionListener a) {
        goBackButton.addActionListener(a);
    }

    public String getUsername() {
        return usernameField.getText().strip();
    }

    public String getPassword() {
        return String.valueOf(passwordField.getPassword());
    }

    public File getPictureFile() {
        return selectedProfilePicture;
    }

    public void reset() {
        usernameField.setText("");
        passwordField.setText("");
        selectedProfilePicture = null;
        profilePictureLabel.setText("");
        profilePicturePreview.setIcon(null);
    }

    private void setup() {
        this.setBackground(Color.decode("#D7EEC8"));
   
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Register", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        add(titleLabel, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Username"), gbc);

        usernameField = new JTextField(25);
        usernameField.setBackground(Color.decode("#F1FBD1"));
        usernameField.setPreferredSize(new Dimension(100, 40));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(usernameField, gbc);

        // Password label and field
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        add(new JLabel("Password"), gbc);

        passwordField = new JPasswordField(25);
        passwordField.setBackground(Color.decode("#F1FBD1"));
        passwordField.setPreferredSize(new Dimension(100, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(passwordField, gbc);

        // Profile picture button
        profilePictureButton = new RoundedButton("Select Profile Picture");
        profilePictureButton.setFont(new Font("Arial", Font.PLAIN, 15));
        profilePictureButton.setPreferredSize(new Dimension(250, 40));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(profilePictureButton, gbc);

        // Profile picture label and preview
        profilePictureLabel = new JLabel();
        gbc.gridy = 6;
        add(profilePictureLabel, gbc);

        profilePicturePreview = new JLabel();
        gbc.gridy = 7;
        add(profilePicturePreview, gbc);

        profilePictureButton.addActionListener(e -> selectProfilePicture());

        // Buttons panel with FlowLayout (like in LoginView)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 50)); 
        buttonPanel.setBackground(Color.decode("#D7EEC8"));

        registerButton = new RoundedButton("Register");
        registerButton.setPreferredSize(new Dimension(200, 80)); 
        registerButton.setFont(new Font("Arial", Font.PLAIN, 25));

        goBackButton = new RoundedButton("Back");
        goBackButton.setPreferredSize(new Dimension(200, 80)); 
        goBackButton.setFont(new Font("Arial", Font.PLAIN, 25));

        buttonPanel.add(registerButton);
        buttonPanel.add(goBackButton);

        gbc.gridy = 8;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        add(buttonPanel, gbc);
    }

    private void selectProfilePicture() {
        selectedProfilePicture = PictureSelector.selectProfilePicture(this);
        if (selectedProfilePicture != null) {
            displayProfilePicture(selectedProfilePicture);
        }
    }

    private void displayProfilePicture(File imageFile) {
        try {
            BufferedImage img = ImageIO.read(imageFile);

            // Resize the image to fit in the label
            Image scaledImg = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);

            // Set the image to the profile picture preview label
            profilePicturePreview.setIcon(new ImageIcon(scaledImg));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public JTextField getUsernameField() {
        return usernameField;
    }
}
