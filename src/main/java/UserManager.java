import ApiManager.DBWrapper;
import Models.UserModel;

import javax.swing.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class UserManager {
    private DBWrapper db;
    public UserManager(DBWrapper db) {
        this.db = db;
    }

    public int addUser(String username, String password, File profilePicture) {
        if (username.length() < 3) {
            throw new IllegalArgumentException("Username must be more than 2 characters");
        }
        if (password.length() < 3) {
            throw new IllegalArgumentException("Password must be more than 2 characters");
        }

        Connection conn = db.connection();
        String query = "INSERT INTO Users (username, password) VALUES (?, ?)";
        try(PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            int res = preparedStatement.executeUpdate();

            if (profilePicture != null) {
                try {
                    setUserAvatar(username, profilePicture);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            return res;
        } catch (Exception e) {
            throw new IllegalArgumentException("Username already taken");
        }
    }
    public ImageIcon setUserAvatar(String username, File profilePicture) throws Exception{
        // Create target path with a new filename for the user's profile picture
        Path targetPath = Paths.get("assets/images/profilePictures/" + username + ".jpg");
        // Ensure the target directory exists
        Files.createDirectories(targetPath.getParent());
        // Copy the image from source to target
        Files.copy(profilePicture.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        return new ImageIcon("assets/images/profilePictures/" + username + ".jpg");
    }

    public UserModel getUser(String username) {
        Connection conn = db.connection();
        String query = "SELECT SUM(estimation) FROM EstimationHistory WHERE username = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
             preparedStatement.setString(1, username);
             ResultSet res = preparedStatement.executeQuery();
             double emi = 0;
             if(res.next()) {
                 emi += res.getDouble("sum");
             }
             File pic = new File("assets/images/profilePictures/" + username + ".jpg");
             if (pic.exists()) {
                 return new UserModel(username, emi, new ImageIcon(pic.getPath()));
             }
             return new UserModel(username, emi);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new UserModel(username);
    }

    public boolean authenticateUser(String username, String password) {
        Connection conn = db.connection();
        String query = "SELECT * FROM Users WHERE username = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            ResultSet res = preparedStatement.executeQuery();
            if (res.next()) {
                return password.equals(res.getString("password"));
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("No such user in DB");
        }
        return false;
    }
    public void resetUser(String name){
        Connection conn = db.connection();
        System.out.println(name);
        String query = "DELETE FROM EstimationHistory WHERE username = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            int t = preparedStatement.executeUpdate();
            System.out.println(t);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
