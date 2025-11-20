package sharing_utilities;

public class SessionUser {
    private static Usershared currentUser;

    public static void setCurrentUser(Usershared user) {
        currentUser = user;
    }

    public static Usershared getCurrentUser() {
        return currentUser;
    }

    public static String getUsername() {
        return currentUser != null ? currentUser.getUsername() : "";
    }

    public static String getRole() {
        return currentUser != null ? currentUser.getRole() : "";
    }

    public static boolean hasRole(String role) {
        return currentUser != null && currentUser.getRole().equalsIgnoreCase(role);
    }

    public static void clearSession() {
        currentUser = null;
    }
}
