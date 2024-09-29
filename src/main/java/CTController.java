import ApiManager.CarbonWrapper;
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
    public CTController(String api) {
        // Initialize models
        CarbonWrapper cw = new CarbonWrapper(api);
        this.cModel = new CTModel(cw);
        this.eModel = new EEModel(cw);
        this.userManager = new UserManager();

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

        loginView.setLoginAction(e -> handleLogin());
        loginView.setCreateUserAction(e -> handleCreateUser());

        userView.setLogoutAction(e -> handleLogut());
        userView.setCarEmissionAction(e -> switchPanel(view));
        userView.setElectricityEmissionAction(e -> switchPanel(eView)); // Uncomment when logic part is updated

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
        int distance = (view.getIntMode() == 0) ? emiWithDistance() : view.getDistance();
        String carYear = view.getSelectedYear();
        if(carYear != null && distance >= 0)
        {
            cModel.setCarYear(carYear);
            cModel.setDistance(distance);
            int emission = cModel.getCarCarbonEmission();
            view.updateEmission (emission, distance);
            updateUser(emission);

        }
        else {
            throw new IllegalArgumentException("The inputted distance is not valid");
        }
    }

    private int emiWithDistance() {
        String dep = view.getDep();
        String dest = view.getDest();

        if (!dep.isEmpty() && !dest.isEmpty()) {
            int distance = DistanceWrapper.getDistance(dep, dest);
            if (distance == -1) {
                JOptionPane.showMessageDialog(this, "Invalid destination or departure",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                return distance;
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please enter destination and departure.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
        return -1;
    }

    private void calcElectricalEmission(){
        String usage = eView.getKWH();
        String country = eView.getSelectedCountry();
        if(country != null && usage != null && !country.isEmpty() && !usage.isEmpty())
        {
            eModel.setCountry(country);
            eModel.setElectricalUsage(usage);
            int emission = eModel.getElectricalEmission();
            eView.updateEmission (emission);
            updateUser(emission);

        }
        else {
            JOptionPane.showMessageDialog(this, "Please enter inputs.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            throw new IllegalArgumentException("The inputted distance is not valid");
        }

    }
    private void handleLogin() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();
        // Authenticate user
        if (userManager.authenticateUser(username, password)) {
            userModel = userManager.getUser(username);
            userView.setUserInfo(userModel.getUsername(), userModel.getMonthlyCarbonEmission());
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
        if (userManager.userExists(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists", "Create User Error", JOptionPane.ERROR_MESSAGE);
        } else {
            // Create the new user (Added default data for emission, for testing)
            userManager.createUser(username, password, 0);
            JOptionPane.showMessageDialog(this, "User created successfully!", "User Created", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    private void handleLogut() {
        userModel = null;
        view.reset();
        eView.reset();
        switchPanel(loginView);
    }
    private void switchPanel(JPanel p) {
        setContentPane(p);
        revalidate();
        repaint();
    }


    private void updateUser(int emission) {
        userModel.addEmission(emission);
        userView.setUserInfo(userModel.getUsername(), userModel.getMonthlyCarbonEmission());
    }

}
