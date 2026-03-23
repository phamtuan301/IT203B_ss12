package btvn.Ex5;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3307/ex5_ss12";
        String username = "root";
        String password = "3001";
        return DriverManager.getConnection(url, username, password);
    }
}
