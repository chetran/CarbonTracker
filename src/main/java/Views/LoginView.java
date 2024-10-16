package Views;

import POJO.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private RoundedButton loginButton;
    private RoundedButton createUserButton;

    public LoginView() {
        setupLoginUI();
    }

    public void reset() {
        usernameField.setText("");
        passwordField.setText("");
    }

    private void setupLoginUI() {
        // Set background color
        this.setBackground(Color.decode("#D7EEC8"));

        // Use GridBagLayout for flexible layout
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;  // To make components stretch horizontally

        // Main title at the top (centered)
        JLabel mainTitleLabel = new JLabel("Welcome to Carbon Tracker", SwingConstants.CENTER);
        mainTitleLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;  // Don't stretch the title
        add(mainTitleLabel, gbc);

        // Username label above the field
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(new JLabel("Username"), gbc);

        // Username input field (centered)
        usernameField = new JTextField(25);
        usernameField.setBackground(Color.decode("#F1FBD1"));
        usernameField.setPreferredSize(new Dimension(100, 40));
        usernameField.setFont(new Font("Arial",Font.PLAIN,16));

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(usernameField, gbc);

        // Password label above the field
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;  // No need to stretch the label
        add(new JLabel("Password"), gbc);

        // Password input field (centered)
        passwordField = new JPasswordField(25);
        passwordField.setBackground(Color.decode("#F1FBD1"));;
        passwordField.setPreferredSize(new Dimension(100, 40));
        passwordField.setFont(new Font("Arial",Font.PLAIN,16));
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(passwordField, gbc);

        // Panel to hold the buttons side by side with spacing
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 50));  // 20px space between buttons
        buttonPanel.setBackground(Color.decode("#D7EEC8"));

        loginButton = new RoundedButton("Login");
        loginButton.setPreferredSize(new Dimension(200, 80));
        loginButton.setFont(new Font("Arial",Font.PLAIN,25));
        
        createUserButton = new RoundedButton("Create User");
        createUserButton.setPreferredSize(new Dimension(200,80));
        createUserButton.setFont(new Font("Arial",Font.PLAIN,25));
        
        buttonPanel.add(loginButton);
        buttonPanel.add(createUserButton);

        // Add button panel to layout
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;  // Don't stretch buttons
        add(buttonPanel, gbc);

        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
    }

    public String getUsername() {
        return usernameField.getText().strip();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void setLoginAction(ActionListener loginAction) {
        loginButton.addActionListener(loginAction);
    }

    public void setCreateUserAction(ActionListener createUserAction) {
        createUserButton.addActionListener(createUserAction);
    }
    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public JTextField getUsernameField() {
        return usernameField;
    }
}
