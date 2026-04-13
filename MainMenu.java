import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu {

    MainMenu() {
        JFrame frame = new JFrame("Stock Portfolio Dashboard");
        // Soft Pastel Aesthetic - Creamy White background
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        // Heading Label
        JLabel heading = new JLabel("DASHBOARD ✨", SwingConstants.CENTER);
        heading.setBounds(50, 20, 300, 30);
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setForeground(new Color(255, 105, 180)); // Deep Pink
        frame.add(heading);

        // Common Button Styling settings
        Color btnColor = new Color(255, 182, 193); // Pastel Pink
        Font btnFont = new Font("SansSerif", Font.BOLD, 13);

        // Buttons Initialization
        JButton addStock = createStyledButton("Add New Stock", btnColor, btnFont);
        JButton viewStock = createStyledButton("Market Watch", btnColor, btnFont);
        JButton buyStock = createStyledButton("Buy Stocks", btnColor, btnFont);
        JButton viewHolding = createStyledButton("Your Portfolio", btnColor, btnFont);
        JButton sellStockButton = createStyledButton("Sell Stocks", btnColor, btnFont);
        JButton transactionButton = createStyledButton("Transaction History", btnColor, btnFont);
        
        // Logout Button - Thoda different color for contrast
        JButton logoutButton = createStyledButton("Logout", new Color(240, 128, 128), btnFont);

        // Action Listeners
        addStock.addActionListener(e -> new AddStockPage());
        viewStock.addActionListener(e -> new ViewStockPage());
        buyStock.addActionListener(e -> new BuyStockPage());
        viewHolding.addActionListener(e -> new ViewHoldingsPage());
        sellStockButton.addActionListener(e -> new SellStockPage());
        transactionButton.addActionListener(e -> new TransactionHistoryPage());

        logoutButton.addActionListener(e -> {
            frame.dispose();
            new LoginPage();
        });

        // UI Layout (Centered symmetric bounds)
        int x = 90, width = 220, height = 35, gap = 45;
        addStock.setBounds(x, 70, width, height);
        viewStock.setBounds(x, 70 + gap, width, height);
        buyStock.setBounds(x, 70 + (gap * 2), width, height);
        viewHolding.setBounds(x, 70 + (gap * 3), width, height);
        sellStockButton.setBounds(x, 70 + (gap * 4), width, height);
        transactionButton.setBounds(x, 70 + (gap * 5), width, height);
        logoutButton.setBounds(x, 70 + (gap * 6), width, height);

        // Adding components to frame
        frame.add(addStock);
        frame.add(viewStock);
        frame.add(buyStock);
        frame.add(viewHolding);
        frame.add(sellStockButton);
        frame.add(transactionButton);
        frame.add(logoutButton);

        frame.setSize(420, 480); 
        frame.setLayout(null);
        frame.setLocationRelativeTo(null); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true);
    }

    // Helper method for clean button styling
    private JButton createStyledButton(String text, Color bg, Font font) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }
}