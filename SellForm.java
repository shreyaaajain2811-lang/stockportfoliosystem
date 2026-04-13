
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SellForm {
    SellForm(String stockName) {
        JFrame frame = new JFrame("SELL STOCK");
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        Font labelFont = new Font("SansSerif", Font.BOLD, 14);
        Color textColor = new Color(80, 80, 80);

        JLabel title = new JLabel("SELL STOCK");
        title.setBounds(130, 15, 200, 30);
        title.setForeground(new Color(255, 105, 180));
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        frame.add(title);

        JLabel stockLabel = new JLabel("Stock Name:");
        stockLabel.setBounds(50, 70, 100, 25);
        stockLabel.setFont(labelFont);
        stockLabel.setForeground(textColor);
        frame.add(stockLabel);

        JTextField stockField = new JTextField(stockName);
        stockField.setBounds(160, 70, 160, 30);
        stockField.setEditable(false);
        frame.add(stockField);

        JLabel qtyLabel = new JLabel("Quantity to Sell:");
        qtyLabel.setBounds(50, 120, 120, 25);
        qtyLabel.setFont(labelFont);
        qtyLabel.setForeground(textColor);
        frame.add(qtyLabel);

        JTextField qtyField = new JTextField();
        qtyField.setBounds(180, 120, 140, 30);
        frame.add(qtyField);

        JButton sellButton = new JButton("CONFIRM SELL");
        sellButton.setBounds(120, 200, 150, 40);
        sellButton.setBackground(new Color(200, 162, 200)); 
        sellButton.setForeground(Color.WHITE);
        sellButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        sellButton.setFocusPainted(false);
        sellButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(sellButton);

        sellButton.addActionListener(e -> {
            try {
                int sellQty = Integer.parseInt(qtyField.getText().trim());
                Connection con = DBConnection.getConnection();
                if(con == null) return;

                // 1. Get stock_id, current_price, AND check current holdings
                PreparedStatement psCheck = con.prepareStatement(
                    "SELECT s.stock_id, s.current_price, h.quantity " +
                    "FROM stocks s JOIN holdings h ON s.stock_id = h.stock_id " +
                    "WHERE s.stock_symbol = ?"
                );
                psCheck.setString(1, stockName);
                ResultSet rs = psCheck.executeQuery();

                if(rs.next()) {
                    int stockId = rs.getInt("stock_id");
                    double currentPrice = rs.getDouble("current_price");
                    int currentHoldings = rs.getInt("quantity");

                    if(sellQty > currentHoldings) {
                        JOptionPane.showMessageDialog(frame, "Itne stocks nahi hain tere paas! 😅");
                        return;
                    }

                    // 2. Update Holdings Table
                    if (currentHoldings == sellQty) {
                        // Agar sab sell kar diya toh row hi delete kar do
                        PreparedStatement psDel = con.prepareStatement("DELETE FROM holdings WHERE stock_id = ?");
                        psDel.setInt(1, stockId);
                        psDel.executeUpdate();
                    } else {
                        // Warna sirf minus karo
                        PreparedStatement psUpdate = con.prepareStatement(
                            "UPDATE holdings SET quantity = quantity - ? WHERE stock_id = ?"
                        );
                        psUpdate.setInt(1, sellQty);
                        psUpdate.setInt(2, stockId);
                        psUpdate.executeUpdate();
                    }

                    // 3. Insert into Transactions
                    PreparedStatement psTrans = con.prepareStatement(
                        "INSERT INTO transactions (transaction_id, portfolio_id, stock_id, transaction_type, quantity, price, transaction_date) " +
                        "VALUES (?, 1, ?, 'SELL', ?, ?, SYSDATE)"
                    );
                    psTrans.setInt(1, (int)(System.currentTimeMillis() % 100000));
                    psTrans.setInt(2, stockId);
                    psTrans.setInt(3, sellQty);
                    psTrans.setDouble(4, currentPrice);
                    psTrans.executeUpdate();

                    // Optional but safe for Oracle
                    // con.commit(); 

                    JOptionPane.showMessageDialog(frame, "Sold! Portfolio updated. 💸");
                    frame.dispose();
                }
                con.close();

            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Shreya, quantity numbers mein daalo! 🙄");
            } catch(Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}