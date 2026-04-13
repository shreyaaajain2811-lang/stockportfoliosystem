import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BuyForm {

    BuyForm(String stockName) {
        JFrame frame = new JFrame("BUY STOCK");
        frame.setSize(400, 400); 
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        Font labelFont = new Font("SansSerif", Font.BOLD, 14);
        Color textColor = new Color(80, 80, 80);

        JLabel title = new JLabel("BUY STOCK");
        title.setBounds(130, 15, 200, 30);
        title.setForeground(new Color(255, 105, 180));
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        frame.add(title);

        JLabel stockLabel = new JLabel("Stock Symbol:");
        stockLabel.setBounds(50, 70, 120, 25);
        stockLabel.setFont(labelFont);
        stockLabel.setForeground(textColor);
        frame.add(stockLabel);

        JTextField stockField = new JTextField(stockName);
        stockField.setBounds(180, 70, 150, 30);
        stockField.setEditable(false);
        frame.add(stockField);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(50, 120, 100, 25);
        qtyLabel.setFont(labelFont);
        qtyLabel.setForeground(textColor);
        frame.add(qtyLabel);

        JTextField qtyField = new JTextField();
        qtyField.setBounds(180, 120, 150, 30);
        frame.add(qtyField);

        JButton buyButton = new JButton("CONFIRM BUY");
        buyButton.setBounds(120, 200, 150, 40);
        buyButton.setBackground(new Color(255, 182, 193));
        buyButton.setForeground(Color.WHITE);
        buyButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        buyButton.setFocusPainted(false);
        buyButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(buyButton);

        buyButton.addActionListener(e -> {
            try {
                String qtyText = qtyField.getText().trim();
                if(qtyText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Quantity dalo Shreya!");
                    return;
                }

                Connection con = DBConnection.getConnection();
                if(con == null) return;

                // 1. Get stock_id AND current_price
                PreparedStatement ps1 = con.prepareStatement(
                        "SELECT stock_id, current_price FROM stocks WHERE stock_symbol=?"
                );
                ps1.setString(1, stockName);
                ResultSet rs = ps1.executeQuery();

                int stockId = -1;
                double currentPrice = 0.0;
                
                if(rs.next()){
                    stockId = rs.getInt("stock_id");
                    currentPrice = rs.getDouble("current_price"); 
                }

                if(stockId == -1){
                    JOptionPane.showMessageDialog(frame, "Stock missing!");
                    return;
                }

                int qty = Integer.parseInt(qtyText);

                // 🔥 2. Insert into Holdings table
                PreparedStatement psHold = con.prepareStatement(
                        "INSERT INTO holdings (holding_id, portfolio_id, stock_id, quantity, buy_price) VALUES (?,?,?,?,?)"
                );
                psHold.setInt(1, (int)(System.currentTimeMillis() % 100000)); 
                psHold.setInt(2, 1); 
                psHold.setInt(3, stockId);
                psHold.setInt(4, qty);
                psHold.setDouble(5, currentPrice);
                psHold.executeUpdate();

                // 🔥 3. NEW: Insert into Transactions table (For History Page)
                PreparedStatement psTrans = con.prepareStatement(
                    "INSERT INTO transactions (transaction_id, portfolio_id, stock_id, transaction_type, quantity, price, transaction_date) " +
                    "VALUES (?, 1, ?, 'BUY', ?, ?, SYSDATE)"
                );
                psTrans.setInt(1, (int)((System.currentTimeMillis() + 1) % 100000)); // Unique ID
                psTrans.setInt(2, stockId);
                psTrans.setInt(3, qty);
                psTrans.setDouble(4, currentPrice);
                psTrans.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Success! Khareed liya. ✨\nPrice: ₹" + String.format("%.2f", currentPrice));
                frame.dispose();
                
                con.close();

            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}