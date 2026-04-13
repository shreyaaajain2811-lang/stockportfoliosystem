import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            // DatabaseTest wali details yahan copy kar de
            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String user = "system"; // <--- Isko "system" kar do
            String pass = "1234";   // <--- Jo DatabaseTest mein chal raha hai

            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e.getMessage());
            return null;
        }
    }
}