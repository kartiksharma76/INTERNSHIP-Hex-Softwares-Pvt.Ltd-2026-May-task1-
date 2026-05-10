package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField cardField;
    JPasswordField pinField;
    JButton signIn, clear, signUp;

    public Login() {
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // Bank Icon Label
        String iconPath = "C:\\Users\\kartik sharma\\OneDrive\\Pictures\\360_F_1891419678_t6StveEsJHLi7kuadzLxp1Mu1lSX4GGr.webp";
        boolean iconLoaded = false;
        try {
            // 1. Try User's WebP Path
            java.io.File file = new java.io.File(iconPath);
            if (file.exists()) {
                Image img = javax.imageio.ImageIO.read(file);
                if (img != null) {
                    displayIcon(img);
                    iconLoaded = true;
                }
            }
            
            // 2. Fallback to icons/bank.png (Resource)
            if (!iconLoaded) {
                java.net.URL resourceURL = ClassLoader.getSystemResource("icons/bank.png");
                if (resourceURL != null) {
                    displayIcon(new ImageIcon(resourceURL).getImage());
                    iconLoaded = true;
                }
            }
            
            // 3. Fallback to icons/bank.png (Local File)
            if (!iconLoaded) {
                java.io.File fallbackFile = new java.io.File("ATM_Banking/icons/bank.png");
                if (fallbackFile.exists()) {
                    displayIcon(javax.imageio.ImageIO.read(fallbackFile));
                    iconLoaded = true;
                }
            }

            if (!iconLoaded) {
                System.err.println("Warning: All icon loading attempts failed.");
            }
        } catch (Exception e) {
            System.err.println("Error loading image: " + e.getMessage());
        }

        // Title
        JLabel title = new JLabel("WELCOME TO ATM");
        title.setFont(new Font("Raleway", Font.BOLD, 36));
        title.setBounds(180, 50, 450, 60);
        add(title);

        // Separator line
        JSeparator sep = new JSeparator();
        sep.setBounds(50, 140, 580, 5);
        add(sep);

        // Card No Label
        JLabel cardLabel = new JLabel("Card No:");
        cardLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        cardLabel.setBounds(100, 200, 150, 30);
        add(cardLabel);

        // Card Field
        cardField = new JTextField();
        cardField.setFont(new Font("Raleway", Font.PLAIN, 16));
        cardField.setBounds(250, 200, 300, 30);
        add(cardField);

        // PIN Label
        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        pinLabel.setBounds(100, 270, 150, 30);
        add(pinLabel);

        // PIN Field
        pinField = new JPasswordField();
        pinField.setFont(new Font("Raleway", Font.PLAIN, 16));
        pinField.setBounds(250, 270, 300, 30);
        add(pinField);

        // Sign In Button
        signIn = new JButton("SIGN IN");
        signIn.setFont(new Font("Raleway", Font.BOLD, 14));
        signIn.setBackground(Color.BLACK);
        signIn.setForeground(Color.WHITE);
        signIn.setBounds(230, 360, 110, 35);
        signIn.addActionListener(this);
        add(signIn);

        // Clear Button
        clear = new JButton("CLEAR");
        clear.setFont(new Font("Raleway", Font.BOLD, 14));
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setBounds(360, 360, 110, 35);
        clear.addActionListener(this);
        add(clear);

        // Sign Up Button
        signUp = new JButton("SIGN UP");
        signUp.setFont(new Font("Raleway", Font.BOLD, 14));
        signUp.setBackground(Color.BLACK);
        signUp.setForeground(Color.WHITE);
        signUp.setBounds(230, 415, 240, 35);
        signUp.addActionListener(this);
        add(signUp);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == signIn) {
            String cardNo = cardField.getText().trim().replace("-", "");
            String pin = new String(pinField.getPassword()).trim();

            if (cardNo.isEmpty() || pin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Card No and PIN!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Conn conn = new Conn();
                if (conn.c == null) {
                    JOptionPane.showMessageDialog(this, "Database Connection Failed! Please check if MySQL is running and credentials are correct in Conn.java.", "Database Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String query = "SELECT * FROM signup3 WHERE card_number = '" + cardNo + "' AND pin = '" + pin + "'";
                ResultSet rs = conn.c.createStatement().executeQuery(query);

                if (rs.next()) {
                    String formNo = rs.getString("form_no");
                    new Transactions(formNo, cardNo);
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Card Number or PIN!", "Error", JOptionPane.ERROR_MESSAGE);
                    cardField.setText("");
                    pinField.setText("");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        } else if (ae.getSource() == clear) {
            cardField.setText("");
            pinField.setText("");

        } else if (ae.getSource() == signUp) {
            new Signup(this);
        }
    }

    private void displayIcon(Image img) {
        Image scaledImg = img.getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(scaledImg));
        iconLabel.setBounds(80, 40, 80, 80);
        add(iconLabel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login());
    }
}
