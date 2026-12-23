package edu.service;
import edu.PasswordUtil;
import edu.model.User;
import edu.repository.UserRepository;
import java.util.List;
import java.util.Optional;
public class UserService {
    private final UserRepository userRepository;
    public UserService() {
        this.userRepository = new UserRepository();
    }
    public String login(String username, String plainTextPassword) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (PasswordUtil.checkPassword(plainTextPassword,
                    user.getPasswordHash())) {
                if (user.getRole().equalsIgnoreCase("Admin") || user.isActive()) {
                    return user.getRole();
                } else {
                    System.out.println("Login failed: User " + username + " is inactive and requires admin approval.");
                    return null;
                }
            }
        }
        System.out.println("Login failed: Invalid username or password for user: " +
                username);
        return null;
    }
    public boolean register(String username, String plainTextPassword, String role,
                            boolean active) {
        if (userRepository.findByUsername(username).isPresent()) {
            System.out.println("Registration failed: Username '" + username + "' already exists.");
            return false;
        }
        String hashedPassword = PasswordUtil.hashPassword(plainTextPassword);
        User newUser = new User(username, hashedPassword, role, active);
        userRepository.save(newUser);
        System.out.println("User '" + username + "' registered successfully with role '" + role + "'. Active: " + active);
        return true;
    }
    public Optional<User> findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public boolean updateUserRoleAndStatus(String username, String newRole, boolean
            newActiveStatus) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            userRepository.updateRoleAndStatus(username, newRole, newActiveStatus);
            System.out.println("User '" + username + "' updated. New Role: " +
                    newRole + ", Active: " + newActiveStatus);
            return true;
        }
        System.out.println("Update failed: User '" + username + "' not found.");
        return false;
    }
    public boolean deleteUser(String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            userRepository.deleteById(userOptional.get().getId());
            System.out.println("User '" + username + "' deleted successfully.");
            return true;
        }
        System.out.println("Delete failed: User '" + username + "' not found.");
        return false;
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
