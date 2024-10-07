package Views;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class RegisterView extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;
    private JButton goBack;
    private JButton profilePictureButton;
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
        goBack.addActionListener(a);
    }
    public String getUsername() {
        return usernameField.getText().strip();
    }
    public String getPassword() {
        return passwordField.getPassword().toString().strip();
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
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Register", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1;
        add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        add(passwordField, gbc);

        // Profile picture button
        profilePictureButton = new JButton("Select Profile Picture");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        add(profilePictureButton, gbc);

        // Profile picture label (for showing selected file name)
        profilePictureLabel = new JLabel();
        gbc.gridy = 5;
        add(profilePictureLabel, gbc);

        // Profile picture preview
        profilePicturePreview = new JLabel();
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(profilePicturePreview, gbc);

        profilePictureButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectProfilePicture();
            }
        });

        registerButton = new JButton("Register");
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        add(registerButton, gbc);

        goBack = new JButton("Login");
        gbc.gridy = 7;
        add(goBack, gbc);
    }

    private void selectProfilePicture() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Profile Picture");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedProfilePicture = fileChooser.getSelectedFile();
            String filePath = selectedProfilePicture.getAbsolutePath();

            // Check if the file is an image by extension and try reading it
            if (isValidImageFile(filePath)) {
                profilePictureLabel.setText("Selected: " + selectedProfilePicture.getName());
                displayProfilePicture(selectedProfilePicture);
            } else {
                profilePictureLabel.setText("Invalid file. Please select a valid image.");
                profilePicturePreview.setIcon(null);  // Clear the preview if it's invalid
            }
        } else {
            profilePictureLabel.setText("No file selected");
        }
    }

    private boolean isValidImageFile(String filePath) {
        // Check the file extension
        String[] validExtensions = {"jpg", "jpeg", "png", "gif"};
        for (String ext : validExtensions) {
            if (filePath.toLowerCase().endsWith(ext)) {
                // Check if the file can be read as an image
                try {
                    BufferedImage img = ImageIO.read(new File(filePath));
                    return img != null;  // Return true if the image can be read
                } catch (IOException e) {
                    return false;  // If an error occurs, it's not a valid image
                }
            }
        }
        return false;  // If no valid extension, return false
    }

    private void displayProfilePicture(File imageFile) {
        try {
            BufferedImage img = ImageIO.read(imageFile);

            // Resize the image to fit in the label (optional, adjust size as needed)
            Image scaledImg = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);

            // Set the image to the profile picture preview label
            profilePicturePreview.setIcon(new ImageIcon(scaledImg));

        } catch (IOException e) {
            profilePictureLabel.setText("Error loading image.");
        }
    }

}
