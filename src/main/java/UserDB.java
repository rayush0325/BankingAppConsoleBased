import java.sql.*;
import java.util.Optional;

public class UserDB {
    static Connection connection;
    static {
        connection = DBConnection.getConnection();
    }
    public static void saveUser(User user){
        String insertQuery = "insert into user values (?, ?, ?, ?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
            preparedStatement.setString(1, user.getUserId());
            preparedStatement.setString(2, user.getUsername());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getPin().toString());
            preparedStatement.executeUpdate();
        }catch (SQLException exception){
            System.out.println(exception.getMessage());
            System.out.println("User not saved");
        }
        System.out.println("user saved successfully");
    }

    public static Optional<User> getUser(String username) {
        String fetchQuery = "select userId, password from user where username = ?" ;
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(fetchQuery);
            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                User user = new User();
                user.setUserId(resultSet.getString("userId"));
                user.setPassword(resultSet.getString("password"));
                return  Optional.of(user);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

}
