import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class CTController extends JFrame {
    private JComboBox<String> carMakeDropdown;
    private JComboBox<String> carModelDropdown;
    private JComboBox<String> carYearDropdown;
    private JTextField distanceInput;
    private JLabel resultLabel;
    private JButton calculateButton;
    private CTModel model;

    private CTView view;

    public CTController(CTModel model) {

        this.model = model;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocation(100, 100);
        setSize(800, 400);


        // UI Components
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding around the panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Space between components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Car Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(34, 139, 34)); // Dark green color
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // Car make dropdown (sorted alphabetically)
        java.util.List<String> sortedMakes = new ArrayList<>(model.getAllMakes());
        Collections.sort(sortedMakes);  // Sort car makes alphabetically
        carMakeDropdown = new JComboBox<>(sortedMakes.toArray(new String[0]));
        carMakeDropdown.setToolTipText("Select the make of the car");

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Select Car Make:"), gbc);
        carMakeDropdown.addActionListener(e -> updateModelDropdown());
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(carMakeDropdown, gbc);

        // Car model dropdown (empty at start)
        carModelDropdown = new JComboBox<>();
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Select Car Model:"), gbc);
        carModelDropdown.addActionListener(e -> updateModelYear());
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(carModelDropdown, gbc);

        carModelDropdown.setToolTipText("Select the model of the car");

        // Car model year (empty at start)
        carYearDropdown = new JComboBox<>();
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Select Model Year:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(carYearDropdown, gbc);

        carYearDropdown.setToolTipText("Select the model year");

        // Distance input field
        distanceInput = new JTextField();
        distanceInput.setToolTipText("Enter the distance traveled in kilometers (e.g., 100)");

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Distance Traveled (km):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        panel.add(distanceInput, gbc);

        // Submit button
        calculateButton = new JButton("Calculate Emissions");
        calculateButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        calculateButton.setBackground(new Color(70, 130, 180)); // Steel blue color
        calculateButton.setForeground(Color.BLACK); // White text
        calculateButton.setToolTipText("Click to calculate the carbon emissions");
        calculateButton.setFocusPainted(false); // Remove focus border
        calculateButton.addActionListener(e -> calcCarbonEmission());

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(calculateButton, gbc);

        // Label to display result
        resultLabel = new JLabel("Carbon Emission: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        resultLabel.setForeground(Color.DARK_GRAY);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(resultLabel, gbc);

        // Add panel to the frame
        //add(panel);
        view = new CTView();
        JSplitPane splitter = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panel, view);
        splitter.setDividerLocation(300);
        splitter.setDividerSize(0);
        splitter.setEnabled(false);
        add(splitter);

        setVisible(true);
    }
    private void updateModelDropdown() {
        String selectedMake = (String) carMakeDropdown.getSelectedItem();

        if (selectedMake != null) {
            model.setMake(selectedMake);
            carModelDropdown.removeAllItems();
            for (String carModel : model.getModelsFromMake()) {
                carModelDropdown.addItem(carModel);
            }
        }
    }
    private void updateModelYear() {
        String selectedModel = (String) carModelDropdown.getSelectedItem();

        if (selectedModel != null) {

            model.setModel(selectedModel);
            carYearDropdown.removeAllItems();
            for (Integer carModelYear : model.getYearsFromModel()) {
                carYearDropdown.addItem(carModelYear.toString());
            }
        }
    }
    private void calcCarbonEmission(){
        Integer distance = Integer.parseInt(distanceInput.getText());
        Integer carYear = Integer.parseInt(carYearDropdown.getSelectedItem().toString());

        if(distance!= null && carYear!=null && distance>=0)
        {
            model.setCarYear(carYear);
            model.setDistance(distance);
            view.updateEmimission(model.getCarCarbonEmission());

        }
        else {
            throw new IllegalArgumentException("The inputted distance is not valid");
        }

    }
/*  Just for testing on previous version
 public static void main(String[] args) {

        JFrame frame = new JFrame("Carbon Emission Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);

        CTView panel = new CTView();
        frame.add(panel);

        frame.setVisible(true);
    } */
}
