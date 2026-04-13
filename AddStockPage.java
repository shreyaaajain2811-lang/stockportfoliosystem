import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddStockPage {

    AddStockPage() {
        JFrame frame = new JFrame("Add New Stock");
        // Soft Pastel Aesthetic - Creamy White background
        frame.getContentPane().setBackground(new Color(255, 245, 245)); 

        // Font settings for a clean look
        Font labelFont = new Font("SansSerif", Font.BOLD, 14);
        Color textColor = new Color(80, 80, 80); // Soft greyish text

        JLabel nameLabel = new JLabel("Stock Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(textColor);
        JTextField nameField = new JTextField();

        JLabel symbolLabel = new JLabel("Symbol:");
        symbolLabel.setFont(labelFont);
        symbolLabel.setForeground(textColor);
        JTextField symbolField = new JTextField();

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setFont(labelFont);
        priceLabel.setForeground(textColor);
        JTextField priceField = new JTextField();

        // Button with a soft pink/pastel green vibe
        JButton addButton = new JButton("ADD STOCK");
        addButton.setBackground(new Color(255, 182, 193)); // Soft Pink
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder());

        // Layout positioning
        nameLabel.setBounds(50, 50, 100, 30);
        nameField.setBounds(160, 50, 160, 30);

        symbolLabel.setBounds(50, 100, 100, 30);
        symbolField.setBounds(160, 100, 160, 30);

        priceLabel.setBounds(50, 150, 100, 30);
        priceField.setBounds(160, 150, 160, 30);

        addButton.setBounds(120, 220, 150, 40);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(symbolLabel);
        frame.add(symbolField);
        frame.add(priceLabel);
        frame.add(priceField);
        frame.add(addButton);

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String symbol = symbolField.getText().trim();
                String priceStr = priceField.getText().trim();

                if(name.isEmpty() || symbol.isEmpty() || priceStr.isEmpty()){
                    JOptionPane.showMessageDialog(frame, "Sabhi fields bharna zaroori hai, Shreya!");
                    return;
                }

                Connection con = DBConnection.getConnection();

                if (con == null) {
                    JOptionPane.showMessageDialog(frame, "Connection Failed! Check if Oracle is running.");
                    return;
                }

                // Query match with your table structure
                String sql = "INSERT INTO stocks (stock_id, stock_symbol, company_name) VALUES (?,?,?)";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, (int)(System.currentTimeMillis() % 100000));
                ps.setString(2, symbol.toUpperCase());
                ps.setString(3, name);

                ps.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Success! Stock added to your portfolio. ✨");

                nameField.setText("");
                symbolField.setText("");
                priceField.setText("");
                
                con.close();

            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Price mein sirf numbers daalo!");
            } catch(Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null); // Screen ke center mein khulega
        frame.setVisible(true);
    }
}