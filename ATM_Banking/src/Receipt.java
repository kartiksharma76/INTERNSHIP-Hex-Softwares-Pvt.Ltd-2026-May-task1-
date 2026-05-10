package src;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Date;

public class Receipt extends JFrame {

    public Receipt(String cardNo) {
        setTitle("ATM Receipt");
        setSize(300, 450);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel bankLabel = new JLabel("INDIAN BANK");
        bankLabel.setFont(new Font("Courier New", Font.BOLD, 18));
        bankLabel.setBounds(80, 20, 200, 30);
        add(bankLabel);

        JLabel line = new JLabel("--------------------------");
        line.setBounds(20, 50, 260, 20);
        add(line);

        JLabel dateLabel = new JLabel("Date: " + new Date().toString().substring(0, 19));
        dateLabel.setFont(new Font("Courier New", Font.PLAIN, 12));
        dateLabel.setBounds(20, 80, 260, 20);
        add(dateLabel);

        JLabel cardLabel = new JLabel("Card: XXXX-XXXX-XXXX-" + cardNo.substring(cardNo.length() - 4));
        cardLabel.setFont(new Font("Courier New", Font.PLAIN, 12));
        cardLabel.setBounds(20, 110, 260, 20);
        add(cardLabel);

        JLabel txnTitle = new JLabel("LAST TRANSACTION");
        txnTitle.setFont(new Font("Courier New", Font.BOLD, 13));
        txnTitle.setBounds(20, 150, 260, 20);
        add(txnTitle);

        try {
            Conn conn = new Conn();
            // Fetch last transaction
            ResultSet rs = conn.c.createStatement().executeQuery(
                "SELECT * FROM bank_account WHERE card_number='" + cardNo + "' ORDER BY transaction_date DESC LIMIT 1"
            );

            if (rs.next()) {
                String type = rs.getString("transaction_type");
                double amt = rs.getDouble("amount");

                JLabel typeLbl = new JLabel("Type:   " + type);
                typeLbl.setFont(new Font("Courier New", Font.PLAIN, 12));
                typeLbl.setBounds(40, 180, 200, 20);
                add(typeLbl);

                JLabel amtLbl = new JLabel("Amount: Rs " + String.format("%.2f", amt));
                amtLbl.setFont(new Font("Courier New", Font.PLAIN, 12));
                amtLbl.setBounds(40, 210, 200, 20);
                add(amtLbl);
            } else {
                JLabel noTxn = new JLabel("No Recent Transactions");
                noTxn.setBounds(40, 180, 200, 20);
                add(noTxn);
            }

            // Calculate balance
            ResultSet rsBal = conn.c.createStatement().executeQuery(
                "SELECT transaction_type, amount FROM bank_account WHERE card_number='" + cardNo + "'"
            );
            double balance = 0;
            while (rsBal.next()) {
                if (rsBal.getString("transaction_type").equalsIgnoreCase("Deposit"))
                    balance += rsBal.getDouble("amount");
                else
                    balance -= rsBal.getDouble("amount");
            }

            JLabel balLine = new JLabel("--------------------------");
            balLine.setBounds(20, 250, 260, 20);
            add(balLine);

            JLabel balLbl = new JLabel("TOTAL BALANCE: Rs " + String.format("%.2f", balance));
            balLbl.setFont(new Font("Courier New", Font.BOLD, 13));
            balLbl.setBounds(20, 280, 260, 20);
            add(balLbl);

        } catch (Exception e) {
            JLabel err = new JLabel("Error loading details");
            err.setBounds(20, 180, 200, 20);
            add(err);
        }

        JLabel footer = new JLabel("Thank you for using our ATM");
        footer.setFont(new Font("Courier New", Font.ITALIC, 10));
        footer.setBounds(60, 360, 200, 20);
        add(footer);

        setVisible(true);
    }
}
