import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;

public class Account {
    static Scanner scanner;
    static {
        scanner = new Scanner(System.in);
    }
    private String accountId;
    private String accountNo;
    private Double balance;
    private String userId;

    public static void createAccount(String userId) {
        double amount = 0;
        while (true){
            System.out.println("Enter opening amount");
            amount = Double.parseDouble(scanner.nextLine());
            if(amount < 5000){
                System.out.println("opening amount must be least 5000");
                System.out.println("Press 0 to exit");
                if(Integer.parseInt(scanner.nextLine()) == 0){
                    return;
                }
            }
            else {
                break;
            }
        }


        Account account = new Account();
        account.setAccountId(UUID.randomUUID().toString());
        account.setAccountNo(Account.createAccountNo());
        account.setUserId(userId);
        account.setBalance(amount);
        AccountDB.saveAccount(account);
    }

    private static String createAccountNo() {
        String bankCode = "251";
        Date date = new Date();
        Long timestamp = date.getTime();
        return bankCode+timestamp;
    }

    public static void viewBalance(String userId) {
//        List<Account> accountList = AccountDB.getAllAccount(userId);
//        for (int i = 0 ; i < accountList.size() ; i++){
//            Account account = accountList.get(i);
//            String accountNo = account.getAccountNo();
//            System.out.printf("Account %d | Account No. : XXXX%s\n",i, accountNo.substring(accountNo.length() - 4));
//        }
//        while (true){
//            System.out.println("Choose Account ");
//            int option = Integer.parseInt(scanner.nextLine());
//            if(option < 0 || option >= accountList.size()){
//                System.out.println("invalid option");
//            }
//            else {
//                System.out.printf("current balance : %f\n",accountList.get(option).balance);
//                break;
//            }
//        }
        Account account = Account.selectAccount(userId);
        if(account == null){
            return;
        }
        System.out.printf("current balance : %f\n",account.getBalance());
    }

    public static void transferMoney(String userId) {
        Connection connection = DBConnection.getConnection();
        try {
            connection.setAutoCommit(false);

            Account senderAccount = Account.selectAccount(userId);
            if(senderAccount == null){
                return;
            }
            System.out.println("Enter amount to transfer");
            double amount = Double.parseDouble(scanner.nextLine());
            if (senderAccount.getBalance() - 5000 < amount) {
                System.out.println("Insufficient balance");
                connection.setAutoCommit(true);
                return;
            }
            Account.updateMoney(senderAccount, senderAccount.getBalance() - amount);
            System.out.println("Enter Receiver Account Number");
            Optional<Account> receiverAccount = AccountDB.getAccount(scanner.nextLine());
            if (receiverAccount == null) {
                System.out.println("Receiver account don't exist");
                connection.setAutoCommit(true);
                return;
            }
            Account account = receiverAccount.get();
            Account.updateMoney(account, account.getBalance() + amount);
            connection.commit();
            connection.setAutoCommit(true);
        }catch (SQLException e) {
        throw new RuntimeException(e);
    }

    }

    public static void depositMoney(String userId) {
        Account account  = Account.selectAccount(userId);
        if(account == null){
            return;
        }
        System.out.println("Enter amount to deposit");
        double amount = Double.parseDouble(scanner.nextLine());
        double newBalance = account.getBalance()+ amount;
        Account.updateMoney(account, newBalance);
    }

    private static void updateMoney(Account account, double amount) {

        account.setBalance(amount);
        AccountDB.saveAccount(account);
    }

    private static Account selectAccount(String userId){
        System.out.println("Select your account");
        List<Account> accountList = AccountDB.getAllAccount(userId);
        if(accountList.size() == 0){
            System.out.println("No account belongs to current user");
            return null;
        }
        String accountNo = "";
        for(int i = 0 ; i < accountList.size() ; i++){

            accountNo = accountList.get(i).getAccountNo();
            System.out.printf("Account %d : AccountNo. (XXXX%s) \n",i, accountNo.substring(accountNo.length() - 4));
        }

        System.out.println("choose account");
        int option = Integer.parseInt(scanner.nextLine());
        if(option < 0 || option >= accountList.size()){
            System.out.println("Invalid choice");
            return  null;
        }
        return accountList.get(option);
    }

    public static void withdrawMoney(String userId) {
        Account account = Account.selectAccount(userId);
        if(account == null){
            return;
        }
        System.out.println("Enter amount to withdraw");
        double amount = Double.parseDouble(scanner.nextLine());
        if(account.getBalance() - 5000 < amount){
            System.out.println("Insufficient balance");
            return;
        }
        double newBalance = account.getBalance() - amount;
        Account.updateMoney(account, newBalance);
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

}
