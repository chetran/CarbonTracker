package Views;

import ApiManager.AirportIATASearch.AirportMatch;
import POJO.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class FEView extends JPanel {
    private JLabel resultLabel;
    private JLabel resultValueLabel;
    private RoundedButton calculateButton;
    private RoundedButton returnToUserInfoButton;
    private JTextField iataCodeFinder;
    private JTextField iataCodeInput1;
    private JTextField iataCodeInput2;
    private JList<String> iataCodeList;
    private DefaultListModel<String> listModel;

    private String topPanelColor;
    private String bottomPanelColor;
    private String font;

    public FEView() {
        setPreferredSize(new Dimension(800, 400));
        setupUI();
    }

    private void setColorsAndFonts(String topColor, String bottomColor, String font){
        this.topPanelColor = topColor;
        this.bottomPanelColor = bottomColor;
        this.font = font;
    }

    public void updateEmission(double value) {
        resultLabel.setText("Estimated Carbon Emission");
        resultValueLabel.setText(String.format("%.1f kg CO2", value));
    }

    public void updateIataList(List<AirportMatch> list) {
        listModel.clear();
        for (AirportMatch match : list) {
            listModel.addElement(match.getAirportName() + " IATA: " + match.getIataCode());
        }
    }

    public void setCalcAction(ActionListener listener) {
        calculateButton.addActionListener(listener);
    }

    public void setReturnToUserInfoAction(ActionListener listener) {
        returnToUserInfoButton.addActionListener(listener);
    }

    public void setIataCodeFinderAction(ActionListener listener) {
        iataCodeFinder.addActionListener(listener);
    }

    public String getIataCodeFinder() {
        return iataCodeFinder.getText();
    }

    public String getIataCodeInput1() {
        return iataCodeInput1.getText();
    }

    public String getIataCodeInput2() {
        return iataCodeInput2.getText();
    }

    public void reset() {
        resultLabel.setText("Estimated Carbon Emission");
        resultValueLabel.setText("");
        iataCodeFinder.setText("");
        iataCodeInput1.setText("");
        iataCodeInput2.setText("");
        iataCodeList.removeAll();
        listModel.clear();
    }

    private void setupUI() {
        setLayout(new BorderLayout());

        setColorsAndFonts("#D7EEC8","#C4DDB8", "Helvetica");

        // Top Panel (Return button and title)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.decode(topPanelColor));
        returnToUserInfoButton = new RoundedButton("Home");
        returnToUserInfoButton.setFont(new Font(font, Font.PLAIN, 20));
        returnToUserInfoButton.setPreferredSize(new Dimension(100, 50));
        topPanel.add(returnToUserInfoButton);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel (Inputs)
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.decode(topPanelColor));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel titleLabel = new JLabel("Flight Carbon Emission Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font(font, Font.BOLD, 36));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 20, 10);
        inputPanel.add(titleLabel, gbc);

        // IATA Code Finder
        gbc.gridwidth = 1;
        JLabel iataFinderLabel = new JLabel("IATA Code Finder:");
        iataFinderLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(iataFinderLabel, gbc);

        iataCodeFinder = new JTextField();
        iataCodeFinder.setFont(new Font(font, Font.PLAIN, 20));
        iataCodeFinder.setToolTipText("Enter any airports or cities to find the IATA code");
        gbc.gridx = 1;
        inputPanel.add(iataCodeFinder, gbc);

        // List to display possible IATA codes
        listModel = new DefaultListModel<>();
        iataCodeList = new JList<>(listModel);
        JScrollPane listScrollPane = new JScrollPane(iataCodeList);
        listScrollPane.setPreferredSize(new Dimension(600, 100));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 2;
        inputPanel.add(listScrollPane, gbc);

        // IATA Code Input 1 (Departure)
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        JLabel depIataLabel = new JLabel("Departure IATA Code:");
        depIataLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 4;
        inputPanel.add(depIataLabel, gbc);

        iataCodeInput1 = new JTextField();
        iataCodeInput1.setFont(new Font(font, Font.PLAIN, 20));
        iataCodeInput1.setToolTipText("Enter the departure IATA code");
        gbc.gridx = 1;
        inputPanel.add(iataCodeInput1, gbc);

        // IATA Code Input 2 (Arrival)
        JLabel arrIataLabel = new JLabel("Arrival IATA Code:");
        arrIataLabel.setFont(new Font(font, Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 5;
        inputPanel.add(arrIataLabel, gbc);

        iataCodeInput2 = new JTextField();
        iataCodeInput2.setFont(new Font(font, Font.PLAIN, 20));
        iataCodeInput2.setToolTipText("Enter the arrival IATA code");
        gbc.gridx = 1;
        inputPanel.add(iataCodeInput2, gbc);

        add(inputPanel, BorderLayout.CENTER);

        // Bottom Panel (calc button and result display)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        bottomPanel.setBackground(Color.decode(bottomPanelColor));

        // Calculate Button
        calculateButton = new RoundedButton("Calculate Emissions");
        calculateButton.setFont(new Font(font, Font.PLAIN, 24));
        calculateButton.setPreferredSize(new Dimension(300, 60));
        bottomPanel.add(calculateButton);

        // Result Panel
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBackground(Color.decode(bottomPanelColor));

        resultLabel = new JLabel("Estimated Carbon Emission", SwingConstants.LEFT);
        resultLabel.setFont(new Font(font, Font.BOLD, 24));
        resultLabel.setOpaque(true);
        resultLabel.setBackground(Color.decode(bottomPanelColor));
        resultLabel.setPreferredSize(new Dimension(400, 30));
        resultPanel.add(resultLabel);

        resultValueLabel = new JLabel("", SwingConstants.LEFT);
        resultValueLabel.setFont(new Font(font, Font.BOLD, 24));
        resultValueLabel.setOpaque(true);
        resultValueLabel.setBackground(Color.decode(bottomPanelColor));
        resultValueLabel.setPreferredSize(new Dimension(400, 30));
        resultPanel.add(resultValueLabel);

        bottomPanel.add(resultPanel);
        add(bottomPanel, BorderLayout.SOUTH);

        // Dynamic resizing for bottom panel (1/4 of window height)
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int height = getHeight();
                bottomPanel.setPreferredSize(new Dimension(0, height / 4));
                bottomPanel.revalidate();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("FEView Test");
        FEView view = new FEView();
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
