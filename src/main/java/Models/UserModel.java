package Models;
// *** = (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)

public class UserModel {
    private String username;
    private String password;
    private int monthlyCarbonEmission;

    public UserModel(String username, String password, int monthlyCarbonEmission) {
        this.username = username;
        this.password = password;
        this.monthlyCarbonEmission = monthlyCarbonEmission;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getMonthlyCarbonEmission() {
        return monthlyCarbonEmission;
    }

    public void setMonthlyCarbonEmission(int emission) {
        this.monthlyCarbonEmission = emission;
    }

    public boolean authenticate(String inputPassword) {
        return password.equals(inputPassword);
    }
}
