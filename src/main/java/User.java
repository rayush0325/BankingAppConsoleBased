import java.util.Optional;
import java.util.Scanner;
import java.util.UUID;

public class User {
    static Scanner scanner;
    static {
        scanner = new Scanner(System.in);
    }

    private String userId;
    private String username;
    private String pin;
    private  String password;




    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static void createUser(){
        User user  = new User();
        try {
            user.setUserId(UUID.randomUUID().toString());
            System.out.println("Enter username");
            String username = scanner.nextLine();
            user.setUsername(username);
            System.out.println("Enter password");
            String password = CustomUtil.encodePassword(scanner.nextLine());
            user.setPassword(password);
            System.out.println("Enter pin");
            //valid pin
            user.setPin(scanner.nextLine());
        }catch (RuntimeException exception){
            System.out.println(exception.getMessage());
            System.out.println("User not created");
        }

        UserDB.saveUser(user);



    }

    public static void authenticateUser() {
        System.out.println("Enter username");
        String username = scanner.nextLine();
        System.out.println("Enter password");
        String password = scanner.nextLine();
        Optional<User> userOptional = UserDB.getUser(username);
        if(userOptional == null){
            System.out.println("username not found");
            return;
        }
        String storedPwd = userOptional.get().getPassword();
        if(CustomUtil.validatePwd(password, storedPwd)){
            Menu.callMenu(userOptional.get().getUserId());
        }
        else {
            System.out.println("incorrect password");
        }

    }


}
