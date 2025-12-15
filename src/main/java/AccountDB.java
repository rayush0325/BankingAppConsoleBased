import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountDB {
    static Connection connection;
    static {
        connection = DBConnection.getConnection();
    }

    public static void saveAccount(Account account) {
        String fetchQuery = "select * from account where accountId = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(fetchQuery);
            preparedStatement.setString(1, account.getAccountId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                //update
                String updateQuery = "update account set balance = ? where accountId = ?";
                preparedStatement = connection.prepareStatement(updateQuery);
                preparedStatement.setDouble(1, account.getBalance());
                preparedStatement.setString(2, account.getAccountId());
                preparedStatement.executeUpdate();

            }
            else{
                //insert
                String insertQuery = "insert into account values (?, ?, ?, ?)";
                preparedStatement = connection.prepareStatement(insertQuery);
                preparedStatement.setString(1, account.getAccountId());
                preparedStatement.setString(2, account.getAccountNo());
                preparedStatement.setDouble(3, account.getBalance());
                preparedStatement.setString(4, account.getUserId());
                preparedStatement.executeUpdate();
                System.out.println("account created successfully");
            }

        }catch (SQLException exception){
            System.out.println(exception.getMessage());
            System.out.println("Account not created");
        }


    }

    public static List<Account> getAllAccount(String userId) {
        List<Account> accountList = new ArrayList<>();
        String fetchQuery = "select accountId, accountNo, balance from account where userId = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(fetchQuery);
            preparedStatement.setString(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                Account account = new Account();
                account.setAccountId(resultSet.getString("accountId"));
                account.setAccountNo(resultSet.getString("accountNo"));
                account.setBalance(resultSet.getDouble("balance"));
                accountList.add(account);
            }

        }catch (SQLException exception){
            System.out.println(exception.getMessage());
        }
        return accountList;
    }

    public static Optional<Account> getAccount(String accountNo) {
        String fetchQuery = "select * from account where accountNo = ?";
        Account account = null;
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(fetchQuery);
            preparedStatement.setString(1, accountNo);
            ResultSet resultSet  = preparedStatement.executeQuery();
            if(resultSet.next()){
                account = new Account();
                account.setAccountId(resultSet.getString("accountId"));
                account.setBalance(resultSet.getDouble("balance"));

            }
        }catch (SQLException exception){
            System.out.println(exception.getMessage());
        }
        return Optional.of(account);
    }
}
