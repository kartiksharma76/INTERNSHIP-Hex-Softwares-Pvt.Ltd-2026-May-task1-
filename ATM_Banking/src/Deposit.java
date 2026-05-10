package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountField;
    JButton depositBtn, backBtn;
    String formNo, cardNo;
    JFrame previousFrame;

    public Deposit(String formNo, String cardNo, JFrame prev) {
        this.formNo = formNo;
        this.cardNo = cardNo;
        this.previousFrame = prev;

        setTitle("ATM - Deposit");
        setLayout(null);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(150, 150, 150));

        // Use ATMHelper for hardware (slots, keypad, etc.)
        JPanel atmBody = ATMHelper.createATMBody(this, depositBtn, amountField, cardNo);
        add(atmBody);

        // Screen
        JPanel screen = new JPanel(null);
        screen.setBounds(80, 50, 600, 420);
        screen.setBackground(Color.BLACK);
        screen.setBorder(BorderFactory.createLoweredBevelBorder());
        atmBody.add(screen);

        JLabel title = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setForeground(Color.WHITE);
        title.setBounds(60, 80, 480, 30);
        screen.add(title);

        amountField = new JTextField();
        amountField.setFont(new Font("Arial", Font.PLAIN, 16));
        amountField.setBounds(80, 140, 420, 35);
        screen.add(amountField);

        depositBtn = new JButton("DEPOSIT");
        depositBtn.setFont(new Font("Arial", Font.BOLD, 13));
        depositBtn.setBounds(170, 240, 210, 40);
        depositBtn.addActionListener(this);
        screen.add(depositBtn);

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
            goBack();
        } else if (ae.getSource() == depositBtn) {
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
                Conn conn = new Conn();
                String query = "INSERT INTO bank_account (form_no, card_number, transaction_type, amount) VALUES('" +
                        formNo + "','" + cardNo + "','Deposit'," + amount + ")";
                conn.c.createStatement().executeUpdate(query);
                JOptionPane.showMessageDialog(this, "Rs " + amount + " Deposited Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                goBack();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void goBack() {
        previousFrame.setVisible(true);
        this.dispose();
    }
}
