package edu.gui.auth;
import edu.service.UserService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.logging.Logger;
public class RegisterWindow extends JFrame {
    private static final Logger LOGGER =
            Logger.getLogger(RegisterWindow.class.getName());
    private final UserService userService;
    private final JFrame parentFrame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    public RegisterWindow(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        this.userService = new UserService();
        setTitle("CRMS User Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parentFrame);
        setResizable(false);
        initComponents();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (RegisterWindow.this.parentFrame != null) {
                    RegisterWindow.this.parentFrame.setEnabled(true);
                    RegisterWindow.this.parentFrame.toFront();
                }}
        });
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
                new String[]{"Detective", "Policeman", "Public"}
        );
        panel.add(roleComboBox, gbc);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill =
                GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton registerButton = new JButton("Register");
        panel.add(registerButton, gbc);
        add(panel, BorderLayout.CENTER);
        registerButton.addActionListener(e -> attemptRegistration());
    }
    private void attemptRegistration() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String role = roleComboBox.getSelectedItem().toString();
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username and password are required.",
                    "Registration Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {boolean registrationSuccess = userService.register(username, password,
                role, false);
            if (registrationSuccess) {
                JOptionPane.showMessageDialog(this,
                        "Registration successful!\nYour account requires admin approval to log in.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                LOGGER.info("New user '" + username + "' registered with role '" +
                        role + "', awaiting admin approval.");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Username already exists. Please choose a different username.",
                        "Registration Failed",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            LOGGER.severe("An unexpected error occurred during registration: " +
                    ex.getMessage());
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "An unexpected error occurred during registration: " +
                            ex.getMessage(),
                    "Registration Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}