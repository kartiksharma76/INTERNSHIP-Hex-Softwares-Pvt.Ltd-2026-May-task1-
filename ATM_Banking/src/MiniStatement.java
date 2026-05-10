package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    JButton exitBtn;
    String formNo, cardNo;
    JFrame previousFrame;

    public MiniStatement(String formNo, String cardNo, JFrame prev) {
        this.formNo = formNo;
        this.cardNo = cardNo;
        this.previousFrame = prev;

        setTitle("Mini Statement");
        setLayout(null);
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // Bank Name
        JLabel bankName = new JLabel("Indian Bank");
        bankName.setFont(new Font("Raleway", Font.BOLD, 20));
        bankName.setHorizontalAlignment(SwingConstants.CENTER);
        bankName.setBounds(0, 20, 500, 35);
        add(bankName);

        // Masked Card Number
        String maskedCard = cardNo.substring(0, 4) + "XXXXXXXXX" + cardNo.substring(cardNo.length() - 4);
        JLabel cardLabel = new JLabel("Card Number:   " + maskedCard);
        cardLabel.setFont(new Font("Raleway", Font.PLAIN, 14));
        cardLabel.setBounds(40, 70, 400, 30);
        add(cardLabel);

        // Transactions Container
        JPanel txnPanel = new JPanel(null);
        txnPanel.setBackground(Color.WHITE);
        txnPanel.setPreferredSize(new Dimension(440, 600)); // Will be adjusted dynamically

        int y = 10;
        double balance = 0;

        try {
            Conn conn = new Conn();
            ResultSet rs = conn.c.createStatement().executeQuery(
                "SELECT * FROM bank_account WHERE card_number='" + cardNo + "' ORDER BY transaction_date ASC"
            );

            while (rs.next()) {
                String date = rs.getString("transaction_date");
                String type = rs.getString("transaction_type");
                double amt = rs.getDouble("amount");

                JLabel txnLabel = new JLabel(date + "   " + type + "   " + String.format("%.2f", amt));
                txnLabel.setFont(new Font("Courier New", Font.PLAIN, 13));
                txnLabel.setBounds(10, y, 420, 25);
                txnPanel.add(txnLabel);
                y += 35;

                if (type.equalsIgnoreCase("Deposit")) balance += amt;
                else balance -= amt;
            }

            txnPanel.setPreferredSize(new Dimension(440, Math.max(y + 20, 300)));

            if (y == 10) {
                JLabel noTxn = new JLabel("No transactions found.");
                noTxn.setFont(new Font("Raleway", Font.ITALIC, 14));
                noTxn.setBounds(100, 50, 250, 30);
                txnPanel.add(noTxn);
            }

        } catch (Exception e) {
            JLabel errorLbl = new JLabel("Error fetching data: " + e.getMessage());
            errorLbl.setBounds(10, 50, 430, 30);
            txnPanel.add(errorLbl);
        }

        JScrollPane scrollPane = new JScrollPane(txnPanel);
        scrollPane.setBounds(30, 110, 440, 230);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(scrollPane);

        // Balance
        JLabel balanceLabel = new JLabel("Your total Balance is Rs " + String.format("%.2f", balance));
        balanceLabel.setFont(new Font("Raleway", Font.BOLD, 14));
        balanceLabel.setBounds(40, 360, 400, 30);
        add(balanceLabel);

        exitBtn = new JButton("Exit");
        exitBtn.setFont(new Font("Raleway", Font.BOLD, 13));
        exitBtn.setBackground(Color.WHITE);
        exitBtn.setBounds(30, 420, 100, 35);
        exitBtn.addActionListener(this);
        add(exitBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        previousFrame.setVisible(true);
        this.dispose();
    }
}
