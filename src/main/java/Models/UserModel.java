package Models;
// *** = (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)

public class UserModel {
    private String username;
    private double totalEmission;
    public UserModel(String username) {
        this(username, 0);
    }

    public UserModel(String username, int emi) {
        this.username = username;
        this.totalEmission = emi;
    }
    public String getUsername() {
        return username;
    }

    public double getTotalCarbonEmission() {
        return totalEmission;
    }
    public void addEmission(double emission) {
        this.totalEmission += emission;
    }
}
