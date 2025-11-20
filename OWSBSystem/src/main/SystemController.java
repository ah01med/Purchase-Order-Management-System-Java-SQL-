//package main;
//
//import java.util.*;
//import model.User;
//import utils.TextFileManager;
////
//// GUI imports for redirection
//import inventoymanager2.ImMain;
//import java_assigment.Order;
//import com.manager.FinanceManagerGUI;
//import PurchaseRequisition.NewJFrame; // Assuming this is your main JFrame for SalesManager
//
//
//public class SystemController {
//    private static Scanner scanner = new Scanner(System.in);
//    private static List<User> users = TextFileManager.loadUsers();
//
//    public static void main(String[] args) {
//        login();
//    }
//
//    private static void login() {
//        System.out.println("=== Welcome to OWSB System ===");
//
//        System.out.print("Enter Username: ");
//        String username = scanner.nextLine();
//
//        System.out.print("Enter Password: ");
//        String password = scanner.nextLine();
//
//        User loggedInUser = authenticate(username, password);
//
//        if (loggedInUser != null) {
//            System.out.println("\nLogin successful! Welcome, " + loggedInUser.getUsername());
//            redirectToMenu(loggedInUser);
//        } else {
//            System.out.println("\nLogin failed. Please try again.");
//        }
//    }
//
//    private static User authenticate(String username, String password) {
//        for (User user : users) {
//            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
//                return user;
//            }
//        }
//        return null;
//    }
//
//    private static void redirectToMenu(User user) {
//        switch (user.getRole()) {
//            case "Admin":
//                new AdminDashboard().setVisible(true);
//                break;
//
//            case "InventoryManager":
//                new ImMain().setVisible(true);
//                break;
//
//            case "PurchaseManager":
//                new Order().setVisible(true);
//                break;
//
//            case "FinanceManager":
//                new FinanceManagerGUI().setVisible(true);
//                break;
//
//            case "SalesManager":
//                new NewJFrame().setVisible(true);
//                break;
//
//            default:
//                System.out.println("Unknown role!");
//        }
//    }
//}
