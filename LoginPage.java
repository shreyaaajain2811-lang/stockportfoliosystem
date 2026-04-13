import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage {
    LoginPage() {
        JFrame frame = new JFrame("Stock Portfolio Login");
        frame.getContentPane().setBackground(new Color(255, 245, 245));

        Font titleFont = new Font("SansSerif", Font.BOLD, 20);
        Font labelFont = new Font("SansSerif", Font.BOLD, 14);
        Color textColor = new Color(80, 80, 80);

        JLabel welcomeLabel = new JLabel("WELCOME BACK ✨");
        welcomeLabel.setBounds(100, 20, 200, 30);
        welcomeLabel.setFont(titleFont);
        welcomeLabel.setForeground(new Color(255, 105, 180));
        frame.add(welcomeLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 30);
        userLabel.setFont(labelFont);
        userLabel.setForeground(textColor);
        frame.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(150, 80, 150, 30);
        userField.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 200)));
        frame.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 130, 100, 30);
        passLabel.setFont(labelFont);
        passLabel.setForeground(textColor);
        frame.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 130, 150, 30);
        passField.setBorder(BorderFactory.createLineBorder(new Color(255, 200, 200)));
        frame.add(passField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(120, 190, 120, 35);
        loginButton.setBackground(new Color(255, 182, 193));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(loginButton);

        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword());

                if (username.equals("admin") && password.equals("1234")) {
                    
                    // 🔥 STARTING THE PRICE SIMULATION THREAD HERE
                    // Taaki login hote hi prices background mein up-down hona shuru ho jayein
                    Thread simulatorThread = new Thread(new StockSimulator());
                    simulatorThread.setDaemon(true); 
                    simulatorThread.start();

                    JOptionPane.showMessageDialog(frame, "Login Successful! Simulation Started. 🌸");
                    frame.dispose(); 
                    new MainMenu(); 
                } else {
                    JOptionPane.showMessageDialog(frame, "Opps! Invalid credentials. Try again!");
                }
            }
        });
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}