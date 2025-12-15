import java.util.Scanner;


public class Main {
    static Scanner scanner;
    public static void main(String[] args) {
       scanner = new Scanner(System.in);
        while(true){
            System.out.println("""
                1. Register
                2. Login
                3. Exit
                """);

            int option = Integer.parseInt(scanner.nextLine());
            //validate user input for not integer value
            if(option < 1 || option > 3){
                System.out.println("invalid option");
                continue;
            }
            if (option == 3){
                exit();
                break;
            }
            switch (option){
                case 1 : User.createUser();
                break;
                case 2 : User.authenticateUser();
                break;
            }

        }

    }
    public static void exit(){
        scanner.close();
        System.out.println("Thank you for visiting our app");
    }
}
