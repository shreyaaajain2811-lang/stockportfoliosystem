import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BuyStockPage {

    BuyStockPage() {
        JFrame frame = new JFrame("Market Watch");
        frame.setSize(600, 450); // Width thodi badha di aesthetic look ke liye
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        JLabel title = new JLabel("LIVE MARKET WATCH 📈");
        title.setBounds(180, 15, 300, 30);
        title.setForeground(new Color(255, 105, 180));
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        frame.add(title);

        // 🔥 Added "PRICE" column at Index 1
        String[] columns = {"SYMBOL", "PRICE", "STATUS", "ACTION"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            Connection con = DBConnection.getConnection();
            if (con != null) {
                // Fetching symbol and current_price
                String query = "SELECT stock_symbol, current_price FROM stocks";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                while(rs.next()){
                    model.addRow(new Object[]{
                        rs.getString(1).toUpperCase(),
                        "₹ " + rs.getDouble(2), // 🔥 Current Price from DB
                        "Available",
                        "CLICK TO BUY"
                    });
                }
                con.close();
            } else {
                JOptionPane.showMessageDialog(frame, "Database connection failed!");
            }
        } catch(Exception e){
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(80, 80, 80));
        table.setGridColor(new Color(255, 220, 220));
        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(255, 182, 193));

        table.getTableHeader().setBackground(new Color(255, 182, 193));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(30, 70, 520, 280);
        pane.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 200)));
        frame.add(pane);

        // 🔥 CLICK EVENT FIX
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());

                // Ab Action column Index 3 par hai
                if(col == 3 && row != -1){
                    String symbol = model.getValueAt(row, 0).toString();
                    new BuyForm(symbol); 
                }
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}