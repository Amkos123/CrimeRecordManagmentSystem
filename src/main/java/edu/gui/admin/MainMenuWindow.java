package edu.gui.admin;
import edu.gui.LoginWindow;
import edu.gui.records.AddCriminalWindow;
import edu.gui.records.EditRecordsWindow;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.logging.Logger;
public class MainMenuWindow extends JFrame {
    private static final Logger LOGGER =
            Logger.getLogger(MainMenuWindow.class.getName());
    private final String username;
    private final String role;
    public MainMenuWindow(String username, String role) {
        this.username = username;
        this.role = role;
        setTitle("CRMS Main Menu - Welcome " + username + " (" + role + ")");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                LOGGER.info("User '" + username + "' (" + role + ") logged out.");
            }
        });
    }
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(0, 2, 10, 10));
        JLabel welcomeLabel = new JLabel("<html><h1 style='textalign:center;'>Welcome to CRMS, "
                + username + "!</h1><p style='text-align:center;'>Your role: <b>"
                + role + "</b></p></html>", SwingConstants.CENTER);
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        addButton(buttonPanel, "View All Criminal Records", e -> uskoro());
        addButton(buttonPanel, "View All Crime Records", e -> uskoro());
        addButton(buttonPanel, "View All Complaints", e -> uskoro());
        addButton(buttonPanel, "View All Charge Sheets", e -> uskoro());
        addButton(buttonPanel, "View All Prisoners", e -> uskoro());
        addButton(buttonPanel, "Crime Mapping", e -> uskoro());
        if (role.equalsIgnoreCase("Admin")) {
            addButton(buttonPanel, "Add/Remove Users", e -> uskoro());
            addButton(buttonPanel, "Assign Roles & Activate Users", e -> uskoro());
            addButton(buttonPanel, "Add Criminal Record", e -> new AddCriminalWindow().setVisible(true));
        }
        if (role.equalsIgnoreCase("Detective") || role.equalsIgnoreCase("Admin")) {
            addButton(buttonPanel, "Edit Criminal Records", e -> new EditRecordsWindow().setVisible(true));
            addButton(buttonPanel, "Search Criminal Records", e -> uskoro());
        }
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> logout());
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        logoutPanel.add(logoutButton);
        mainPanel.add(new JScrollPane(buttonPanel), BorderLayout.CENTER);
        mainPanel.add(logoutPanel, BorderLayout.SOUTH);
        add(mainPanel);
    }
    private void addButton(JPanel panel, String text, java.awt.event.ActionListener
            listener) {
        JButton button = new JButton(text);
        button.addActionListener(listener);
        panel.add(button);
    }
    private void uskoro() {
        JOptionPane.showMessageDialog(this, "Funkcionalnost dolazi u Vjezbi 4.");
    }
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            LOGGER.info("User '" + username + "' (" + role + ") logged out.");
            new LoginWindow().setVisible(true);
            this.dispose();
        }
    }
}
