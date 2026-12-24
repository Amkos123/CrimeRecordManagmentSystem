package edu.gui;
import edu.service.UserService;
import edu.gui.admin.MainMenuWindow;
import edu.gui.auth.RegisterWindow;
import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;
public class LoginWindow extends JFrame {
    private static final Logger LOGGER =
            Logger.getLogger(LoginWindow.class.getName());
    private final UserService userService;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    public LoginWindow() {
        userService = new UserService();
        setTitle("CRMS Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }
    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        usernameField = new JTextField(15);
        panel.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        roleComboBox = new JComboBox<>(
                new String[]{"Admin", "Detective", "Policeman", "Public"}
        );
        panel.add(roleComboBox, gbc);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill =
                GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        panel.add(buttonPanel, gbc);
        add(panel, BorderLayout.CENTER);
        loginButton.addActionListener(e -> attemptLogin());
        registerButton.addActionListener(e -> openRegisterWindow());
    }
    private void attemptLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String selectedRole = roleComboBox.getSelectedItem().toString();
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password.",
                    "Login Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            String authenticatedRole = userService.login(username, password);
            if (authenticatedRole != null) {
                if (!authenticatedRole.equalsIgnoreCase(selectedRole)) {
                    JOptionPane.showMessageDialog(this,
                            "Selected role does not match your account's actual role.",
                            "Access Denied",
                            JOptionPane.ERROR_MESSAGE);
                    LOGGER.warning("Login attempt: User " + username + " selected role " + selectedRole
                                    + " but actual role is " + authenticatedRole);
                    return;
                }
                JOptionPane.showMessageDialog(this,
                        "Welcome " + username + " (" + authenticatedRole + ")",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                new MainMenuWindow(username, authenticatedRole).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid username, password, or account is inactive.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            LOGGER.severe("An unexpected error occurred during login: " +
                    ex.getMessage());
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "An unexpected error occurred during login: " + ex.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    private void openRegisterWindow() {
        SwingUtilities.invokeLater(() -> {
            RegisterWindow registerWindow = new RegisterWindow(this);
            registerWindow.setVisible(true);
            this.setEnabled(false);
        });
    }
}