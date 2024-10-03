import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;
import ApiManager.DistanceWrapper;
import ApiManager.KwhAverage;
import Models.CTModel;
import Models.EEModel;
import Models.UserModel;
import Views.CTView;
import Views.EEView;
import Views.LoginView;
import Views.UserView;

import javax.swing.*;

public class CTController extends JFrame {
    private CTModel cModel;
    private CTView view;
    private LoginView loginView;
    private UserView userView;
    private UserModel userModel;
    private UserManager userManager;
    private EEModel eModel;
    private EEView eView;
    private DBWrapper db;
    public CTController(String api) {
        // Initialize models
        this.db = new DBWrapper();
        CarbonWrapper cw = new CarbonWrapper(api, this.db);
        this.cModel = new CTModel(cw, db);
        this.eModel = new EEModel(cw, db);
        this.userManager = new UserManager(db);


        // Views setup
        this.view = new CTView(cModel.getAllMakes());
        this.eView = new EEView(eModel.getAllCountries());
        this.loginView = new LoginView();
        this.userView = new UserView();

        // Setup Actions
        eView.setReturnToUserInfoAction(e -> {
            switchPanel(userView);
            eView.reset();
        });
        eView.setCalcAction(e -> calcElectricalEmission());
        eView.setAverageAction(e -> averageKwhHandler());

        loginView.setLoginAction(e -> handleLogin());
        loginView.setCreateUserAction(e -> handleCreateUser());

        userView.setLogoutAction(e -> handleLogut());
        userView.setCarEmissionAction(e -> switchPanel(view));
        userView.setElectricityEmissionAction(e -> switchPanel(eView)); // Uncomment when logic part is updated
        userView.setResetEmissionsAction(e -> resetUser());

        view.setMakeDropdownAction(e -> updateModelDropdown());
        view.setModelDropdownAction(e -> updateModelYear());
        view.setCalcAction(e -> calcCarbonEmission());
        view.setModeAction(e -> view.switchMode());
        view.setReturnToUserInfoAction(e -> {
            switchPanel(userView);
            view.reset();
        }); // For return to User info panel/screen

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocation(600, 300);
        setSize(850, 450);

        // Start off with login screen
        setContentPane(loginView);
        setVisible(true);
    }
    private void updateModelDropdown() {
        String selectedMake = view.getSelectedMake();
        if (selectedMake != null) {
            cModel.setMake(selectedMake);
            view.updateModelDropdown(cModel.getModelsFromMake());
        }
    }
    private void updateModelYear() {
        String selectedModel = view.getSelectedModel();
        if (selectedModel != null) {
            cModel.setModel(selectedModel);
            view.updateModelYear(cModel.getYearsFromModel());
        }
    }
    private void calcCarbonEmission(){
        try {
            int distance = (view.getIntMode() == 0) ? emiWithDistance() : view.getDistance();
            String carYear = view.getSelectedYear();

            cModel.setCarYear(carYear);
            cModel.setDistance(distance);
            float emission = cModel.getCarCarbonEmission(userModel.getUsername());
            view.updateEmission (emission, distance);
            updateUser(emission);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,"Error: " + e.getMessage(),
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    private int emiWithDistance() {
        String dep = view.getDep();
        String dest = view.getDest();

        if (!dep.isEmpty() && !dest.isEmpty()) {
            int distance = DistanceWrapper.getDistance(dep, dest);
            return distance;
        } else {
            throw new IllegalArgumentException("Invalid departure or destination");
        }
    }

    private void calcElectricalEmission(){
        try {
            float usage = eView.getKWH();
            String country = eView.getSelectedCountry();

            eModel.setCountry(country);
            eModel.setElectricalUsage(usage);
            float emission = eModel.getElectricalEmission(userModel.getUsername());
            eView.updateEmission (emission);
            updateUser(emission);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }


    }
    private void handleLogin() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();
        // Authenticate user
        if (userManager.authenticateUser(username, password)) {
            userModel = userManager.getUser(username);
            userView.setUserInfo(userModel.getUsername(), userModel.getTotalCarbonEmission());
            // Switch to user info panel after login
            switchPanel(userView);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void handleCreateUser() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();
        // Check if the username is available ( We could improve on this since same name should be allowed) ***
        try {
            userManager.addUser(username, password);
            JOptionPane.showMessageDialog(this, "User created successfully!", "User Created", JOptionPane.INFORMATION_MESSAGE);
            loginView.reset();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Registration error", JOptionPane.INFORMATION_MESSAGE);
        }

    }
    private void handleLogut() {
        userModel = null;
        view.reset();
        eView.reset();
        loginView.reset();
        switchPanel(loginView);
    }
    private void switchPanel(JPanel p) {
        setContentPane(p);
        revalidate();
        repaint();
    }

    private void updateUser(float emission) {
        userModel.addEmission(emission);
        userView.setUserInfo(userModel.getUsername(), userModel.getTotalCarbonEmission());
    }
    private void resetUser() {
        String username = loginView.getUsername();
        userManager.resetUser(username);
        userModel = userManager.getUser(username);
        userView.setUserInfo(userModel.getUsername(), userModel.getTotalCarbonEmission());
        JOptionPane.showMessageDialog(this, "Emissions reset successfully!", "Reset", JOptionPane.INFORMATION_MESSAGE);
    }

    private void averageKwhHandler() {
        eView.setKwhInput(KwhAverage.getPerDay(EEModel.getCountryCode(eView.getSelectedCountry())));
    }

}
