import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewHoldingsPage {

    ViewHoldingsPage() {
        JFrame frame = new JFrame("Your Portfolio Holdings");
        frame.setSize(500, 400);
        frame.setLayout(null);
        // Matching Soft Pastel Theme ✨
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        // 🔥 TITLE
        JLabel title = new JLabel("YOUR PORTFOLIO 🌸");
        title.setBounds(150, 15, 300, 30);
        title.setForeground(new Color(255, 105, 180)); // Deep Pink
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        frame.add(title);

        String[] columns = {"STOCK SYMBOL", "TOTAL QUANTITY"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        try {
            Connection con = DBConnection.getConnection();
            if (con != null) {
                String query = "SELECT s.stock_symbol, h.quantity " +
                               "FROM holdings h JOIN stocks s ON h.stock_id = s.stock_id";

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString(1).toUpperCase(),
                        rs.getInt(2)
                    });
                }
                con.close();
            } else {
                JOptionPane.showMessageDialog(frame, "Database Connection Failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔥 NON-EDITABLE TABLE
        JTable table = new JTable(model) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // 🔥 TABLE STYLING (Aesthetic Look)
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(80, 80, 80));
        table.setGridColor(new Color(255, 220, 220));
        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(255, 182, 193));

        // Header Styling
        table.getTableHeader().setBackground(new Color(255, 182, 193));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(30, 70, 430, 250);
        pane.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 200)));
        pane.getViewport().setBackground(Color.WHITE);

        frame.add(pane);

        // Center on screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}