import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TransactionHistoryPage {

    TransactionHistoryPage() {
        JFrame frame = new JFrame("Transaction History");
        frame.setSize(600, 450); // Thoda bada size for better view
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        JLabel title = new JLabel("TRANSACTION LOG 📜");
        title.setBounds(180, 15, 300, 30);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(new Color(255, 105, 180));
        frame.add(title);

        String[] columns = {"TYPE", "STOCK", "QTY", "PRICE", "DATE"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        try {
            Connection con = DBConnection.getConnection();
            if (con != null) {
                String query = "SELECT t.transaction_type, s.stock_symbol, t.quantity, t.price, t.transaction_date " +
                               "FROM transactions t JOIN stocks s ON t.stock_id = s.stock_id " +
                               "ORDER BY t.transaction_date DESC";

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString(1), 
                        rs.getString(2).toUpperCase(), 
                        rs.getInt(3), 
                        // 🔥 Fix: Formatting price to 2 decimal places
                        "₹ " + String.format("%.2f", rs.getDouble(4)), 
                        rs.getString(5)
                    });
                }
                con.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(255, 220, 220));
        table.getTableHeader().setBackground(new Color(255, 182, 193));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 70, 520, 280); 
        scrollPane.getViewport().setBackground(Color.WHITE);
        frame.add(scrollPane);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}