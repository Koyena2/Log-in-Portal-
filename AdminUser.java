public class AdminUser extends User {

    public AdminUser(String username, String password) {
        super(username, password);
    }

    public void showAdminPanel() {
        System.out.println("Admin Panel Accessed");
    }
}

