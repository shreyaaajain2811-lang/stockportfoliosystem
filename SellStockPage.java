import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SellStockPage {

    SellStockPage() {
        JFrame frame = new JFrame("Select Stock to Sell");
        frame.setSize(600, 450); // Thoda width badha di columns ke liye
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        JLabel title = new JLabel("YOUR HOLDINGS ✨");
        title.setBounds(200, 15, 250, 30);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(new Color(255, 105, 180));
        frame.add(title);

        // 🔥 Added "Market Price" to the columns
        String[] columns = {"Stock Name", "Quantity", "Market Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        try {
            Connection con = DBConnection.getConnection();
            if (con != null) {
                // 🔥 Updated JOIN query to fetch current_price from stocks table
                String query = "SELECT s.stock_symbol, h.quantity, s.current_price " +
                               "FROM holdings h JOIN stocks s ON h.stock_id = s.stock_id";

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString(1).toUpperCase(),
                        rs.getInt(2),
                        "₹ " + rs.getDouble(3) // Simulator jo price update kar raha hai
                    });
                }
                con.close();
            } else {
                JOptionPane.showMessageDialog(frame, "Database Connection Failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        
        // Table Styling
        table.setRowHeight(35);
        table.setSelectionBackground(new Color(255, 182, 193));
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.getTableHeader().setBackground(new Color(255, 182, 193));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(40, 60, 500, 250); // Width adjusted
        pane.getViewport().setBackground(Color.WHITE);
        frame.add(pane);

        JLabel infoLabel = new JLabel("Tip: Click on a row to sell that stock at Market Price");
        infoLabel.setBounds(40, 330, 400, 20);
        infoLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        infoLabel.setForeground(Color.GRAY);
        frame.add(infoLabel);

        // 🔥 CLICK EVENT
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    String stockName = model.getValueAt(row, 0).toString();
                    new SellForm(stockName); 
                }
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}