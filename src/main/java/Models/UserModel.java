package Models;
// *** = (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)

import javax.swing.*;

public class UserModel {
    private String username;
    private double totalEmission;
    private ImageIcon profilePic;
    public UserModel(String username) {
        this(username, 0);
    }

    public UserModel(String username, double emi) {
        this(username, emi, null);
    }

    public UserModel(String username, double emi, ImageIcon pic) {
        this.username = username;
        this.totalEmission = emi;
        this.profilePic = pic;
    }

    public ImageIcon getProfilePic() {
        return profilePic;
    }
    public String getUsername() {
        return username;
    }

    public void setImage(ImageIcon i) {
        profilePic = i;
    }

    public double getTotalCarbonEmission() {
        return totalEmission;
    }
    public void addEmission(double emission) {
        this.totalEmission += emission;
    }
}
