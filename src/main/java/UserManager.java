import ApiManager.DBWrapper;
import Models.UserModel;

import java.io.File;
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
            return res;
        } catch (Exception e) {
            throw new IllegalArgumentException("Username already taken");
        }
    }

    public static void main(String[] args) {

    }

    public UserModel getUser(String username) {
        Connection conn = db.connection();
        String query = "SELECT SUM(estimation) FROM EstimationHistory WHERE username = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
             preparedStatement.setString(1, username);
             ResultSet res = preparedStatement.executeQuery();
             int emi = 0;
             if(res.next()) {
                 emi += res.getInt("sum");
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
        String query = "DELETE FROM EstimationHistory WHERE username = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setProfilePicture() {

    }
}
