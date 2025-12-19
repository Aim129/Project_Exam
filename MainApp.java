public class MainApp {
    public static void main(String[] args) {
        AuthProvider provider = new OAuthAdapter();

        String token = provider.login("user:password");
        if (token != null) {
            System.out.println("Login successful, token: " + token);

            boolean valid = provider.validateToken(token);
            System.out.println("Token valid: " + valid);

            provider.logout(token);
        } else {
            System.out.println("Login failed");
        }
    }
}