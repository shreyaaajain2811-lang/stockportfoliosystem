import java.sql.*;
import java.util.Random;

public class StockSimulator implements Runnable {
    public void run() {
        Random rand = new Random();
        while (true) {
            try {
                Connection con = DBConnection.getConnection();
                if (con != null) {
                    Statement stmt = con.createStatement();
                    // Saare stocks ke prices ko +/- 1-2% fluctuate karo
                    String sql = "UPDATE stocks SET current_price = current_price * (1 + (DBMS_RANDOM.VALUE(-0.02, 0.02)))";
                    stmt.executeUpdate(sql);
                    con.close();
                    System.out.println("Prices updated in background... ✨");
                }
                // Har 10 seconds mein update hoga
                Thread.sleep(10000); 
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}