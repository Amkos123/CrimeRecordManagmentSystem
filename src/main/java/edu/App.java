package edu;
import edu.model.User;
import edu.service.UserService;
public class App {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.register("admin", "admin123", "Admin", true);
        userService.register("detektiv", "detektiv123", "Detective", false);
        userService.register("admin", "nesto", "Admin", true);
        System.out.println();
        System.out.println("Prijava admin/admin123 -> " + userService.login("admin",
                "admin123"));
        System.out.println("Prijava admin/pogresna -> " + userService.login("admin",
                "pogresna"));
        System.out.println("Prijava detektiv/detektiv123 -> " +
                userService.login("detektiv", "detektiv123"));
        System.out.println();
        System.out.println("Svi korisnici u bazi:");
        for (User u : userService.getAllUsers()) {
            System.out.println(" " + u);
        }
        MongoDBConnection.closeConnection();
    }
}
