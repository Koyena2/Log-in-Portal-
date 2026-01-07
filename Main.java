public class Main {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        new LoginPage(authService);
    }
}
