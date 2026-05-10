package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton okBtn;
    JFrame previousFrame;
    String formNo, cardNo;

    public BalanceEnquiry(String formNo, String cardNo, JFrame prev) {
        this.formNo = formNo;
        this.cardNo = cardNo;
        this.previousFrame = prev;

        setTitle("Balance Enquiry");
        setLayout(null);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("BALANCE ENQUIRY");
        title.setFont(new Font("Raleway", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(0, 30, 450, 35);
        add(title);

        double balance = 0;
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.c.createStatement().executeQuery(
                "SELECT transaction_type, amount FROM bank_account WHERE card_number='" + cardNo + "'"
            );
            while (rs.next()) {
                if (rs.getString("transaction_type").equals("Deposit"))
                    balance += rs.getDouble("amount");
                else
                    balance -= rs.getDouble("amount");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }

        String maskedCard = cardNo.substring(0, 4) + "XXXXXX" + cardNo.substring(cardNo.length() - 4);

        JLabel cardLbl = new JLabel("Card: " + maskedCard);
        cardLbl.setFont(new Font("Raleway", Font.PLAIN, 15));
        cardLbl.setBounds(60, 100, 330, 30);
        add(cardLbl);

        JLabel balanceLbl = new JLabel("Available Balance: Rs " + String.format("%.2f", balance));
        balanceLbl.setFont(new Font("Raleway", Font.BOLD, 17));
        balanceLbl.setForeground(new Color(0, 128, 0));
        balanceLbl.setBounds(60, 150, 330, 35);
        add(balanceLbl);

        okBtn = new JButton("OK");
        okBtn.setFont(new Font("Raleway", Font.BOLD, 14));
        okBtn.setBackground(Color.BLACK);
        okBtn.setForeground(Color.WHITE);
        okBtn.setBounds(170, 215, 100, 35);
        okBtn.addActionListener(this);
        add(okBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        previousFrame.setVisible(true);
        this.dispose();
    }
}
