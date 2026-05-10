package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Withdrawal extends JFrame implements ActionListener {

    JTextField amountField;
    JButton withdrawBtn, backBtn;
    String formNo, cardNo;
    JFrame previousFrame;

    public Withdrawal(String formNo, String cardNo, JFrame prev) {
        this.formNo = formNo;
        this.cardNo = cardNo;
        this.previousFrame = prev;

        setTitle("ATM - Cash Withdrawal");
        setLayout(null);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(150, 150, 150));

        // Use ATMHelper for hardware (slots, keypad, etc.)
        JPanel atmBody = ATMHelper.createATMBody(this, withdrawBtn, amountField, cardNo);
        add(atmBody);

        JPanel screen = new JPanel(null);
        screen.setBounds(80, 50, 600, 420);
        screen.setBackground(Color.BLACK);
        screen.setBorder(BorderFactory.createLoweredBevelBorder());
        atmBody.add(screen);

        JLabel title = new JLabel("ENTER AMOUNT YOU WANT TO WITHDRAW");
        title.setFont(new Font("Arial", Font.BOLD, 14));
        title.setForeground(Color.WHITE);
        title.setBounds(60, 80, 480, 30);
        screen.add(title);

        amountField = new JTextField();
        amountField.setFont(new Font("Arial", Font.PLAIN, 16));
        amountField.setBounds(80, 140, 420, 35);
        screen.add(amountField);

        withdrawBtn = new JButton("WITHDRAW");
        withdrawBtn.setFont(new Font("Arial", Font.BOLD, 13));
        withdrawBtn.setBounds(170, 240, 210, 40);
        withdrawBtn.addActionListener(this);
        screen.add(withdrawBtn);

        backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Arial", Font.BOLD, 13));
        backBtn.setBounds(170, 295, 210, 40);
        backBtn.addActionListener(this);
        screen.add(backBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            previousFrame.setVisible(true);
            this.dispose();
        } else if (ae.getSource() == withdrawBtn) {
            String amtStr = amountField.getText().trim();
            if (amtStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an amount!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                double amount = Double.parseDouble(amtStr);
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be greater than 0!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (amount % 100 != 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be in multiples of 100!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Check balance
                double balance = getBalance();
                if (amount > balance) {
                    JOptionPane.showMessageDialog(this, "Insufficient Balance!\nAvailable Balance: Rs " + balance, "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Conn conn = new Conn();
                String query = "INSERT INTO bank_account (form_no, card_number, transaction_type, amount) VALUES('" +
                        formNo + "','" + cardNo + "','Withdrawal'," + amount + ")";
                conn.c.createStatement().executeUpdate(query);
                JOptionPane.showMessageDialog(this, "Rs " + amount + " Withdrawn Successfully!\nPlease collect your cash.", "Success", JOptionPane.INFORMATION_MESSAGE);
                previousFrame.setVisible(true);
                this.dispose();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private double getBalance() throws Exception {
        Conn conn = new Conn();
        ResultSet rs = conn.c.createStatement().executeQuery(
            "SELECT transaction_type, amount FROM bank_account WHERE card_number='" + cardNo + "'"
        );
        double balance = 0;
        while (rs.next()) {
            if (rs.getString("transaction_type").equals("Deposit"))
                balance += rs.getDouble("amount");
            else
                balance -= rs.getDouble("amount");
        }
        return balance;
    }
}
