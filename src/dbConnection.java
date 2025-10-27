import java.sql.*;

public class dbConnection {
    private static final String url = "jdbc:mysql://localhost:3306/PRODUCTSDATA?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String user = "root";
    private static final String password = "Kathir@123";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            return DriverManager.getConnection(url, user, password);
        }
        catch (ClassNotFoundException e) {
            throw new SQLException("Mysql Not Connected ", e);
        }
    }
}
