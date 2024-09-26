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
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the GIF'
        ImageIcon butterfly = new ImageIcon("assets/images/gifs/buttefly.gif");
        ImageIcon flowers = new ImageIcon("assets/images/gifs/flowers.gif");
        g.drawImage(flowers.getImage(), (int) (getWidth()*0.2), (int) (getHeight() * 0.7), (int) (getWidth()*0.3) , (int) (getHeight() * 0.3), this);
        g.drawImage(flowers.getImage(), (int) (getWidth()*0.5) , (int) (getHeight() * 0.7), (int) (getWidth()*0.3) , (int) (getHeight() * 0.3), this);
        //g.drawImage(butterfly.getImage(), (int) (getWidth()*0.4)  , (int) (getHeight() * 0.1), (int) (getWidth()*0.1) , (int) (getHeight() * 0.1), this);
    }
    public String getUsername() {
        return usernameField.getText();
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
