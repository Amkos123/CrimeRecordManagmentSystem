package edu;
import com.formdev.flatlaf.FlatDarculaLaf;
import edu.gui.LoginWindow;
import edu.service.UserService;
import javax.swing.*;
public class App {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarculaLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf LookAndFeel.");
            ex.printStackTrace();
        }MongoDBConnection.getDatabase();
        System.out.println("CRMS Application Starting...");
        UserService userService = new UserService();
        if (userService.findUserByUsername("admin").isEmpty()) {
            userService.register("admin", "1234", "Admin", true);
            System.out.println("Default Admin user created.");
        } else {
            System.out.println("Admin user already exists.");
        }
        if (userService.findUserByUsername("detective1").isEmpty()) {
            userService.register("detective1", "abcd", "Detective", true);
            System.out.println("Default Detective user created.");
        } else {
            System.out.println("Detective user already exists.");
        }
        SwingUtilities.invokeLater(() -> {
            LoginWindow loginWindow = new LoginWindow();
            loginWindow.setVisible(true);
        });
    }
}
