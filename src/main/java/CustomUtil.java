import org.mindrot.jbcrypt.BCrypt;

public class CustomUtil {
    public static String encodePassword(String password){
        String encodedPwd;
        encodedPwd = BCrypt.hashpw(password, BCrypt.gensalt());
        return encodedPwd;
    }
    public static boolean validatePwd(String givenPwd, String storedPwd){
        return BCrypt.checkpw(givenPwd, storedPwd);
    }
}
