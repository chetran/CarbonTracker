import ApiManager.*;
import Models.*;
import Views.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.time.LocalDate;
import java.util.Map;

public class CTController extends JFrame {

    private boolean emissionsLoaded = false; //to check if emissions are already loaded

    private CTModel cModel;
    private CTView view;
    private LoginView loginView;
    private UserView userView;
    private UserModel userModel;
    private UserManager userManager;
    private EEModel eModel;
    private FEModel fModel;
    private EEView eView;
    private FEView fView;
    private StatView sView;
    private StatModel sModel;
    private DBWrapper db;
    private DatabaseModel dmodel;
    private RegisterView rView;
    private TransportView transportView;
    private SettingView settingView;

    public CTController(String api, DBWrapper db) {
        // Initialize models
        this.db = db;
        this.dmodel = new DatabaseModel(db);
        CarbonWrapper cw = new CarbonWrapper(api, this.db);
        this.cModel = new CTModel(cw, db, dmodel);
        this.eModel = new EEModel(cw, db, dmodel);
        this.fModel = new FEModel(cw, db, dmodel);
        this.userManager = new UserManager(db);
        this.sModel = new StatModel();

        // Views setup
        this.view = new CTView(cModel.getAllMakes());
        this.eView = new EEView(eModel.getAllCountries());
        this.fView = new FEView();
        this.loginView = new LoginView();
        this.userView = new UserView();
        this.sView = new StatView();
        this.rView = new RegisterView();
        this.transportView = new TransportView();
        this.settingView = new SettingView();

        // Setup Actions
        eView.setReturnToUserInfoAction(e -> {
            switchPanel(userView);
        });
        eView.setCalcAction(e -> calcElectricalEmission());
        eView.setAverageAction(e -> averageKwhHandler());

        fView.setReturnToUserInfoAction(e -> {
            switchPanel(userView);
            eView.reset();
        });
        fView.setCalcAction(e -> calcFlightEmission());
        fView.setIataCodeFinderAction(e -> handleIataCodeFinder());

        loginView.setLoginAction(e -> handleLogin());
        loginView.setCreateUserAction(e -> switchPanel(rView));
        loginView.getPasswordField().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });

        userView.setLogoutAction(e -> handleLogut());
        userView.setTransporEmissionAction(e -> switchPanel(transportView));
        userView.setElectricityEmissionAction(e -> switchPanel(eView));

        userView.setStatisticsAction(e -> {
            loadDataAndDisplayChart(userModel.getUsername());
            switchPanel(sView);
            
        });
        userView.setSettingsButtonAction(e -> {switchPanel(settingView);
        settingView.setUserInfo(userModel.getUsername());
        });
        settingView.setChangeProfilePicAction(e -> changeAvatar());
        settingView.setHomeButtonAction(e -> switchPanel(userView));
        settingView.setResetDataAction(e -> resetUser());
        transportView.setFlightEmissionAction(e -> switchPanel(fView));
        transportView.setCarEmissionAction(e -> switchPanel(view));

        view.setMakeDropdownAction(e -> updateModelDropdown());
        view.setModelDropdownAction(e -> updateModelYear());
        view.setCalcAction(e -> calcCarbonEmission());
        view.setModeAction(e -> view.switchMode());
        view.setReturnToUserInfoAction(e -> {
            switchPanel(userView);
        });
        sView.setReturnToUserInfoAction(e -> switchPanel(userView));

        rView.setRegisterAction(e -> handleCreateUser());
        rView.setGoBackAction(e -> {
            switchPanel(loginView);
        });


        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1050, 900));

        // Start off with login screen
        setContentPane(loginView);
        loginView.getUsernameField().requestFocusInWindow();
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



    private void calcCarbonEmission() {
        try {
            int distance = (view.getIntMode() == 0) ? emiWithDistance() : view.getDistance();
            String carYear = view.getSelectedYear();

            cModel.setCarYear(carYear);
            cModel.setDistance(distance);
            double emission = cModel.getCarCarbonEmission(userModel.getUsername());
            view.updateEmission(emission, distance);
            updateUser(emission);

            sModel.addEmission(userModel.getUsername(),LocalDate.now().getMonthValue(), emission);
           // loadDataAndDisplayChart(userModel.getUsername());

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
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
        double usage = eView.getKWH();
        String country = eView.getSelectedCountry();
        if(country != null && !country.isEmpty())
        {
            eModel.setCountry(country);
            eModel.setElectricalUsage(usage);
            double emission = eModel.getElectricalEmission(userModel.getUsername());
            eView.updateEmission (emission);
            updateUser(emission);

            sModel.addEmission(userModel.getUsername(),LocalDate.now().getMonthValue(), emission);
            loadDataAndDisplayChart(userModel.getUsername());
        }
        else {
            JOptionPane.showMessageDialog(this, "Please enter inputs.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            throw new IllegalArgumentException("The inputted distance is not valid");
        }
    }

    private void calcFlightEmission() {
        String dep = fView.getIataCodeInput1();
        String dest = fView.getIataCodeInput2();

        if (!dep.isEmpty() && !dest.isEmpty()) {
            fModel.setDepString(dep);
            fModel.setDesString(dest);
            double emission = fModel.getFlightEmissions(userModel.getUsername());
            fView.updateEmission(emission);
            updateUser(emission);

            sModel.addEmission(userModel.getUsername(),LocalDate.now().getMonthValue(), emission);
            loadDataAndDisplayChart(userModel.getUsername());
        } else {
            JOptionPane.showMessageDialog(this, "Please enter inputs.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
      
    }

    private void handleIataCodeFinder() {
        String code = fView.getIataCodeFinder();
        fView.updateIataList(AirportIATASearch.getIATACodes(code));
    }

    private void handleLogin() {
        emissionsLoaded = false;
        String username = loginView.getUsername();
        String password = loginView.getPassword();
        // Authenticate user
        if (userManager.authenticateUser(username, password)) {
            userModel = userManager.getUser(username);
            ImageIcon profilePic = userModel.getProfilePic();
            if (profilePic == null) {
                profilePic = new ImageIcon("assets/images/defaultPP.png");
            }
            userView.setUserInfo(userModel.getUsername(), userModel.getTotalCarbonEmission());
            userView.setProfilePictureLabel(profilePic);
            userView.setSizeProfilePictureLabel(getProfileSize());
            settingView.setProfilePictureLabel(profilePic);
            settingView.setSizeProfilePictureLabel(getProfileSize());
            // Switch to user info panel after login
            sModel.resetEmissions(username); // makes sure that we dont re - load data.
            switchPanel(userView);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int getProfileSize() {
        int height = getHeight();
        int width = getWidth();
        int side;
        if (height >= width) {
            side = width / 5;
        } else {
            side = height / 5;
        }
        return side;
    }

    private void handleCreateUser() {
        String username = rView.getUsername();
        String password = rView.getPassword();
        File profilePic = rView.getPictureFile();
        try {
            userManager.addUser(username, password, profilePic);
            JOptionPane.showMessageDialog(this, "User created successfully!", "User Created", JOptionPane.INFORMATION_MESSAGE);
            switchPanel(loginView);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Registration error", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleLogut() {
        userModel = null;
        resetViews();
        switchPanel(loginView);
    }

    private void resetViews() {
        view.reset();
        eView.reset();
        loginView.reset();
        rView.reset();
        fView.reset();
    }

    private void switchPanel(JPanel p) {
        resetViews();
        setContentPane(p);
        if (p.getClass().getSimpleName().equals("LoginView")) {
            loginView.getUsernameField().requestFocusInWindow();
        } else if (p.getClass().getSimpleName().equals("RegisterView")) {
            rView.getUsernameField().requestFocusInWindow();
        }
        revalidate();
        repaint();
    }

    private void updateUser(double emission) {
        userModel.addEmission(emission);
        userView.setUserInfo(userModel.getUsername(), userModel.getTotalCarbonEmission());
    }
    private void resetUser() {
        if (confirmation()) {
            String username = userModel.getUsername();
            userManager.resetUser(username);
            userModel = userManager.getUser(username);
            userView.setUserInfo(userModel.getUsername(), userModel.getTotalCarbonEmission());

            // Reset emissions in the model for the current user
            sModel.resetEmissions(username);
            // Optionally clear the chart or reset to empty state
            sView.displayChart(sModel.getEmissions(username)); // Update the chart for the current user
            emissionsLoaded = false;
            JOptionPane.showMessageDialog(this, "Emissions reset successfully!", "Reset", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private boolean confirmation() {
        int response = JOptionPane.showConfirmDialog(
                this,
                "Are you sure?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        return response == JOptionPane.YES_OPTION;
    }

    private void averageKwhHandler() {
        eView.setKwhInput(KwhAverage.getPerDay(EEModel.getCountryCode(eView.getSelectedCountry())));
    }

    public void loadDataAndDisplayChart(String userName) {
        // Check if emissions are already loaded
        if (!emissionsLoaded) {
            // Load emissions for the user from the database
            Map<Integer, Double> newEmissions = dmodel.getMonthlyEmission(userName, 2024);
    
            // Update StatModel with loaded emissions
            for (Map.Entry<Integer, Double> entry : newEmissions.entrySet()) {
                int month = entry.getKey();
                double emission = entry.getValue();
                
                // Use the existing addEmission method in StatModel
                sModel.addEmission(userModel.getUsername(),month, emission);
            }
    
            // Mark emissions as loaded
            emissionsLoaded = true;
        }
    
        // Update the chart with the current emissions
        sView.displayChart(sModel.getEmissions(userName)); // Pass the username to get specific emissions
    }

    private void changeAvatar() {
        try {
            File p = PictureSelector.selectProfilePicture(userView);
            if (p == null) {
                return;
            }
            userModel.setImage(userManager.setUserAvatar(userModel.getUsername(), p));
            userView.setProfilePictureLabel(userModel.getProfilePic());
            userView.setSizeProfilePictureLabel(getProfileSize());
            settingView.setProfilePictureLabel(userModel.getProfilePic());
            settingView.setSizeProfilePictureLabel(getProfileSize());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
}
