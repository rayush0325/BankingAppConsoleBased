import java.util.Scanner;

public class Menu {
    static Scanner scanner;
    public static void callMenu(String userId) {
        System.out.println("LoggedIn successfully");
        //
        scanner = new Scanner(System.in);
        while (true){
            System.out.println("""
                Main Menu
                0. LogOut
                1. View Balance
                2. Deposit Money
                3. Withdraw Money
                4. Transfer Money
                5. Create Account
                """);

            int option = Integer.parseInt(scanner.nextLine());//validate input for integer value
            if(option < 0 || option > 5){
                System.out.println("invalid option");
                continue;
            }
            if(option == 0){
//                Menu.exitMenu(scanner);
                break;
            }
            switch (option){

                case 1 : Account.viewBalance(userId);
                break;
                case 2 : Account.depositMoney(userId);
                break;
                case 3 : Account.withdrawMoney(userId);
                break;
                case 4 : Account.transferMoney(userId);
                break;
                case 5 : Account.createAccount(userId);
                break;
            }
        }



    }

//    private static void exitMenu(Scanner scanner) {
//        scanner.close();
//    }
}
