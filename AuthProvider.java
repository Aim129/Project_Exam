public interface AuthProvider {

    String login(String credentials);

    void logout(String token);

    boolean validateToken(String token);
}