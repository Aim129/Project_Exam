import javax.naming.AuthenticationException;
import javax.naming.Context;
import javax.naming.directory.InitialDirContext;
import java.util.Hashtable;

public class LDAPAdapter implements AuthProvider {
    private final String ldapUrl;
    private final String baseDn;

    public LDAPAdapter(String ldapUrl, String baseDn) {
        this.ldapUrl = ldapUrl;
        this.baseDn = baseDn;
    }

    @Override
    public String login(String credentials) {

        String[] parts = credentials.split(":");
        if (parts.length != 2) return null;

        String username = parts[0];
        String password = parts[1];
        String userDn = "cn=" + username + "," + baseDn;

        Hashtable<String, String> env = new Hashtable<>();
        env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
        env.put(Context.PROVIDER_URL, ldapUrl);
        env.put(Context.SECURITY_AUTHENTICATION, "simple");
        env.put(Context.SECURITY_PRINCIPAL, userDn);
        env.put(Context.SECURITY_CREDENTIALS, password);

        try {
            new InitialDirContext(env);

            return "ldap_session_" + username;
        } catch (AuthenticationException e) {
            System.out.println("LDAP authentication failed: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.out.println("LDAP error: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void logout(String token) {
        System.out.println("LDAP logout for token: " + token);
    }

    @Override
    public boolean validateToken(String token) {
        return token != null && token.startsWith("ldap_session_");
    }
}