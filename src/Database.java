import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    final static String url = "jdbc:mysql://localhost:3306/pomodoro_timer";
    final static String username = "root";
    final static String password = "2004";

    static public Connection connect() {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            System.out.println("Connection to Database failed.");
        }
        return null;
    }


}
