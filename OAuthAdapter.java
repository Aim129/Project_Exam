public class OAuthAdapter implements AuthProvider {

    @Override
    public String login(String credentials) {
        System.out.println("OAuth login with credentials: " + credentials);
        return "oauth_token_" + System.currentTimeMillis();
    }

    @Override
    public void logout(String token) {
        System.out.println("OAuth logout for token: " + token);
    }

    @Override
    public boolean validateToken(String token) {
        System.out.println("OAuth validate token: " + token);
        return token != null && token.startsWith("oauth_token_");
    }
}