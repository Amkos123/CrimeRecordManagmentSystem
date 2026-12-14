package edu;
import org.mindrot.jbcrypt.BCrypt;
public class PasswordUtil {
    public static String hashPassword(String plainTextPassword) {
        return BCrypt.hashpw(plainTextPassword, BCrypt.gensalt(12));
    }
    public static boolean checkPassword(String plainTextPassword, String
            hashedPassword) {
        try {
            return BCrypt.checkpw(plainTextPassword, hashedPassword);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: Invalid hashed password format encountered. "
                    + e.getMessage());
            return false;
        }
    }
}