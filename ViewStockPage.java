import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewStockPage {

    ViewStockPage() {
        JFrame frame = new JFrame("Market Watch");
        frame.setSize(600, 450); 
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        JLabel title = new JLabel("LIVE MARKET LIST 📈");
        title.setBounds(180, 15, 300, 30);
        title.setForeground(new Color(255, 105, 180)); 
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        frame.add(title);

        String[] columns = {"STOCK SYMBOL", "CURRENT PRICE", "STATUS"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            Connection con = DBConnection.getConnection();
            if (con != null) {
                // Fetching both symbol and price
                String query = "SELECT stock_symbol, current_price FROM stocks";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString(1).toUpperCase(),
                        "₹ " + String.format("%.2f", rs.getDouble(2)), // Format to 2 decimal places
                        "Active"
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
        pane.getViewport().setBackground(Color.WHITE);
        frame.add(pane);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}