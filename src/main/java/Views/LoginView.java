package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createUserButton;
    public LoginView() {
        setupLoginUI();
    }

    public void reset() {
        usernameField.setText("");
        passwordField.setText("");
    }
    private void setupLoginUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1;
        add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        add(passwordField, gbc);

        loginButton = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        add(loginButton, gbc);

        createUserButton = new JButton("Create User");
        gbc.gridy = 4;
        add(createUserButton, gbc);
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
}
