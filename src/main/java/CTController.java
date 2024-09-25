import ApiManager.CarbonFileManager;
import Models.CTModel;
import Models.EEModel;
import Models.UserModel;
import Views.CTView;
import Views.EEView;
import Views.LoginView;
import Views.UserView;

import javax.swing.*;
import java.util.Set;

/*
  *** = (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)
 */

public class CTController extends JFrame {
    private CTModel model;
    private CTView view;
    private LoginView loginView;
    private UserView userView;
    private UserModel userModel;
    private UserManager userManager;
    
    // Test when the database, model and carbonWrapper is updated
    private EEModel eModel;
    private EEView eView;
    private Set<String> countries;


    public CTController(CTModel model) {

        /* For testing only
        this.countries = new HashSet<>();
        countries.add("Sweden");
        countries.add("Norway");
        countries.add("Finland");
        countries.add("Denmark");
        countries.add("Iceland");
        */
 
        // This part works with hardcoded set<String> of countries, Logic group needs to take care of database and Models.EEModel.
        this.model = model;
        this.eModel = new EEModel("7jjUps6OEDbltYqmvAWO0Q");
        this.countries = CarbonFileManager.loadCountries("assets/supportedCountries.txt");
        this.loginView = new LoginView();
        this.userView = new UserView();
        this.view = new CTView(model.getAllMakes());


        this.eView = new EEView(countries);
        eView.setReturnToUserInfoAction(e -> showUserPanel());
        eView.setCalcAction(e -> calcElectricalEmission());

         // Initialize user manager (Here we could get data from a database, change however needed to make it work)
         this.userManager = new UserManager();
 
         // For Views.LoginView
         loginView.setLoginAction(e -> handleLogin());
         loginView.setCreateUserAction(e -> handleCreateUser());

            // For Views.UserView
        userView.setLogoutAction(e -> showLoginPanel());
        userView.setCarEmissionAction(e -> showCarEmissionPanel());
        userView.setElectricityEmissionAction(e -> showElectricalEmissionPanel()); // Uncomment when logic part is updated

        view = new CTView(model.getAllMakes());
        view.setMakeDropdownAction(e -> updateModelDropdown());
        view.setModelDropdownAction(e -> updateModelYear());
        view.setCalcAction(e -> calcCarbonEmission());
        view.setReturnToUserInfoAction(e -> showUserPanel()); // For return to User info panel/screen

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocation(100, 100);
        setSize(800, 400);

        // Start off with login screen
        setContentPane(loginView);
        setVisible(true);

    }
    private void updateModelDropdown() {
        String selectedMake = view.getSelectedMake();
        if (selectedMake != null) {
            model.setMake(selectedMake);
            view.updateModelDropdown(model.getModelsFromMake());
        }
    }
    private void updateModelYear() {
        String selectedModel = view.getSelectedModel();
        if (selectedModel != null) {
            model.setModel(selectedModel);
            view.updateModelYear(model.getYearsFromModel());
        }
    }
    private void calcCarbonEmission(){
        Integer distance = view.getDistance();
        String carYear = view.getSelectedYear();
        if(carYear != null && distance >= 0)
        {
            model.setCarYear(carYear);
            model.setDistance(distance);
            view.updateEmission (model.getCarCarbonEmission());

        }
        else {
            throw new IllegalArgumentException("The inputted distance is not valid");
        }

    }

    /* This is just a place holder method, not sure how  the logic group intends to do it,
       incase it is similar to the car carbon calc then it should work¨
    */
    private void calcElectricalEmission(){
        String usage = eView.getKWH();
        String country = eView.getSelectedCountry();
        if(country != null && usage != null)
        {
            eModel.setCountry(country);
            eModel.setElectricalUsage(usage);
            eView.updateEmission (eModel.getElectricalEmission());

        }
        else {
            throw new IllegalArgumentException("The inputted distance is not valid");
        }

    }


 // Handle the login process
 private void handleLogin() {
    String username = loginView.getUsername();
    String password = loginView.getPassword();

    // Authenticate user
    if (userManager.authenticateUser(username, password)) {
        userModel = userManager.getUser(username);
        userView.setUserInfo(userModel.getUsername(), userModel.getMonthlyCarbonEmission());

        // Switch to user info panel after login
        setContentPane(userView);
        revalidate();
        repaint();
    } else {
        JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
    }
}

// Handle user creation  ***
private void handleCreateUser() {
    String username = loginView.getUsername();
    String password = loginView.getPassword();

    // Check if the username is available ( We could improve on this since same name should be allowed) ***
    if (userManager.userExists(username)) {
        JOptionPane.showMessageDialog(this, "Username already exists", "Create User Error", JOptionPane.ERROR_MESSAGE);
    } else {
        // Create the new user (Added default data for emission, for testing)
        userManager.createUser(username, password, 300); 
        JOptionPane.showMessageDialog(this, "User created successfully!", "User Created", JOptionPane.INFORMATION_MESSAGE);
    }
}

// Show the login panel
private void showLoginPanel() {
    setContentPane(loginView);
    revalidate();
    repaint();
}

// Show the car emission tracker panel
private void showCarEmissionPanel() {
    setContentPane(view);
    revalidate();
    repaint();
}


// Show the electrical emission tracker panel, uncomment when all logic parts have been updated.

private void showElectricalEmissionPanel() {
    setContentPane(eView);
    revalidate();
    repaint();
}


// Show the user information panel
private void showUserPanel() {
    setContentPane(userView);
    revalidate();
    repaint();
}

    


}
