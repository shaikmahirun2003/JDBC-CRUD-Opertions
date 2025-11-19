package operations;



import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // ✅ Database credentials (used everywhere)
    public static final String URL_WITH_DB = "jdbc:mysql://localhost:3306/jdbc_crud?useSSL=false&serverTimezone=UTC";
    public static final String URL_ROOT = "jdbc:mysql://localhost:3306/"; // For creating DB
    public static final String USER = "root";
    public static final String PASSWORD = "Mysql@09";

    // ✅ Get connection to existing database
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL_WITH_DB, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}