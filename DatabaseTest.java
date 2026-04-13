import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseTest {
    public static void main(String[] args) {
        // Shreya, make sure password '1234' wahi hai jo tune installation ke time rakha tha
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system"; 
        String password = "1234"; 

        try {
            // Driver load karna
            Class.forName("oracle.jdbc.driver.OracleDriver");

            System.out.println("Connecting to Oracle Database...");
            Connection con = DriverManager.getConnection(url, user, password);

            if (con != null) {
                System.out.println("Congratulations! stockapp database connected. 🎉");
                
                // 4. Test Query (Current database user check karne ke liye)
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT user FROM dual");
                
                if(rs.next()) {
                    System.out.println("Current active user in Oracle: " + rs.getString(1));
                }
                
                con.close();
                System.out.println("Connection closed successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Error: Driver nahi mila! JAR file path check karo.");
        } catch (Exception e) {
            System.out.println("Connection Failed! Check if Oracle Services are running.");
            e.printStackTrace();
        }
    }
}