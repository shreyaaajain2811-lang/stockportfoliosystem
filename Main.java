import java.sql.*;

public class Main {
    public static void main(String[] args) {
        // Humne jo DBConnection banaya hai, wahi use karenge
        Connection con = DBConnection.getConnection();
        
        if (con != null) {
            System.out.println("Connected to Oracle successfully, Shreya! ✨");
            
            try {
                Statement stmt = con.createStatement();
                
                // Tera table structure check karte hue query
                String sql = "SELECT * FROM STOCKS"; 
                ResultSet rs = stmt.executeQuery(sql);
                
                System.out.println("--- YOUR STOCK PORTFOLIO ---");
                System.out.println("ID | SYMBOL | COMPANY");
                
                while (rs.next()) {
                    // Table columns: stock_id (1), stock_symbol (2), company_name (3)
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3));
                }
                
                con.close();
                System.out.println("----------------------------");
                
            } catch (SQLException e) {
                System.out.println("Query Error: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Connection failed! Check your Oracle services and password.");
        }
    }
}