//package utils;
//
//import model.User;
//
//public class Session {
//    private static User currentUser;
//
//    public static void setCurrentUser(User user) {
//        currentUser = user;
//    }
//
//    public static User getCurrentUser() {
//        return currentUser;
//    }
//
//    public static String getUsername() {
//        return currentUser != null ? currentUser.getUsername() : "";
//    }
//
//    public static String getRole() {
//        return currentUser != null ? currentUser.getRole() : "";
//    }
//
//    public static void clearSession() {
//        currentUser = null;
//    }
//}