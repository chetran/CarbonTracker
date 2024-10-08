package Models;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class PictureSelector {

    public static File selectProfilePicture(JComponent component) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Profile Picture");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        File selectedProfilePicture;

        int result = fileChooser.showOpenDialog(component);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedProfilePicture = fileChooser.getSelectedFile();
            String filePath = selectedProfilePicture.getAbsolutePath();

            // Check if the file is an image by extension and try reading it
            try {
                if (isValidImageFile(filePath)) {
                    return selectedProfilePicture;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(component, "Error: " + e.getMessage(), "Registration error", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        return null;
    }

    private static boolean isValidImageFile(String filePath) {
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
        throw new IllegalArgumentException("Not a valid image type. Supported: jpg, jpeg, png, gif");
    }
}
