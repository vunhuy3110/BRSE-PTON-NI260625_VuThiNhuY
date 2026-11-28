import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/db_hotel_management";
    private static final String user = "root";
    private static final String password = "12345678";

    public static Connection getDBConnection()
    throws SQLException {
        return DriverManager.getConnection(url,user,password);
    }
}
