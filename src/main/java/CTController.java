import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;
import Models.CTModel;
import Models.DatabaseModel;
import Models.EEModel;
import Models.StatModel;
import Models.UserModel;
import Views.CTView;
import Views.EEView;
import Views.LoginView;
import Views.StatView;
import Views.UserView;

import java.time.LocalDate;
import java.util.Map;

import javax.swing.*;

import org.jfree.data.time.TimeSeriesCollection;

public class CTController extends JFrame {
    private CTModel cModel;
    private CTView view;
    private LoginView loginView;
    private UserView userView;
    private UserModel userModel;
    private UserManager userManager;
    private EEModel eModel;
    private EEView eView;
    private StatView sView;
    private StatModel sModel;
    private DBWrapper db;
    private DatabaseModel dmodel;
    public CTController(String api) {
        // Initialize models
        this.db = new DBWrapper();
        this.dmodel = new DatabaseModel(db);
        CarbonWrapper cw = new CarbonWrapper(api, this.db);
        this.cModel = new CTModel(cw, db, dmodel);
        this.eModel = new EEModel(cw, db, dmodel);
        this.userManager = new UserManager(db);
        this.sModel = new StatModel();

        // Views setup
        this.view = new CTView(cModel.getAllMakes());
        this.eView = new EEView(eModel.getAllCountries());
        this.loginView = new LoginView();
        this.userView = new UserView();
        this.sView = new StatView();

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
        userView.setStatisticsAction(e -> {
            loadDataAndDisplayChart(userModel.getUsername());
            switchPanel(sView);
        });
        

        view.setMakeDropdownAction(e -> updateModelDropdown());
        view.setModelDropdownAction(e -> updateModelYear());
        view.setCalcAction(e -> calcCarbonEmission());
        view.setModeAction(e -> view.switchMode());
        view.setReturnToUserInfoAction(e -> {
            switchPanel(userView);
            view.reset();
        }); // For return to User info panel/screen
        sView.setReturnToUserInfoAction(e -> switchPanel(userView));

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
    private void calcCarbonEmission(){ // Update the vhart in this for dynamic changes 
        try {
            int distance = (view.getIntMode() == 0) ? emiWithDistance() : view.getDistance();
            String carYear = view.getSelectedYear();

            cModel.setCarYear(carYear);
            cModel.setDistance(distance);
            float emission = cModel.getCarCarbonEmission(userModel.getUsername());
            view.updateEmission (emission, distance);
            updateUser(emission);

            sModel.addEmission(LocalDate.now().getMonthValue(), emission);
            loadDataAndDisplayChart(userModel.getUsername());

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

    private void calcElectricalEmission() {
        String usage = eView.getKWH();
        String country = eView.getSelectedCountry();
        
        if (country != null && usage != null && !country.isEmpty() && !usage.isEmpty()) {
            eModel.setCountry(country);
            eModel.setElectricalUsage(usage);
            float emission = eModel.getElectricalEmission(userModel.getUsername());
            eView.updateEmission(emission);
            updateUser(emission);
    
            // Add to the monthly emissions in StatModel
            sModel.addEmission(LocalDate.now().getMonthValue(), emission);
            
            // Load data and update the chart to reflect the new cumulative emissions
            loadDataAndDisplayChart(userModel.getUsername());
        } else {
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


    public void loadDataAndDisplayChart(String userName) {
        sModel.loadEmissions(dmodel.getMonthlyEmission(userName, 2024));
    
        // Debugging: Check the emissions loaded
        System.out.println("Loaded emissions: " + sModel.getEmissions());
    
        // Display the updated chart
        sView.displayChart(sModel.getEmissions()); // This should reflect cumulative emissions
    }
    




}
