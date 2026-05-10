package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FastCash extends JFrame implements ActionListener {

    JButton btn100, btn500, btn1000, btn2000, btn5000, btn10000, backBtn;
    String formNo, cardNo;
    JFrame previousFrame;

    public FastCash(String formNo, String cardNo, JFrame prev) {
        this.formNo = formNo;
        this.cardNo = cardNo;
        this.previousFrame = prev;

        setTitle("ATM - Fast Cash");
        setLayout(null);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(150, 150, 150));

        // Use ATMHelper for hardware (slots, keypad, etc.)
        JPanel atmBody = ATMHelper.createATMBody(this, null, null, cardNo);
        add(atmBody);

        JPanel screen = new JPanel(null);
        screen.setBounds(80, 50, 600, 420);
        screen.setBackground(Color.BLACK);
        screen.setBorder(BorderFactory.createLoweredBevelBorder());
        atmBody.add(screen);

        JLabel title = new JLabel("SELECT FAST CASH AMOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 17));
        title.setForeground(Color.WHITE);
        title.setBounds(120, 30, 380, 35);
        screen.add(title);

        btn100 = makeBtn("Rs 100", 50, 100, screen);
        btn500 = makeBtn("Rs 500", 300, 100, screen);
        btn1000 = makeBtn("Rs 1000", 50, 160, screen);
        btn2000 = makeBtn("Rs 2000", 300, 160, screen);
        btn5000 = makeBtn("Rs 5000", 50, 220, screen);
        btn10000 = makeBtn("Rs 10000", 300, 220, screen);

        backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Arial", Font.BOLD, 13));
        backBtn.setBounds(180, 300, 210, 40);
        backBtn.addActionListener(this);
        screen.add(backBtn);

        // Map physical side buttons
        ATMHelper.addSideButtonsInteractions(atmBody, btn100, btn500, btn1000, btn2000, btn5000, btn10000, backBtn);

        setVisible(true);
    }

    private JButton makeBtn(String text, int x, int y, JPanel screen) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBounds(x, y, 200, 40);
        btn.addActionListener(this);
        screen.add(btn);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            previousFrame.setVisible(true);
            this.dispose();
            return;
        }

        double amount = 0;
        if (ae.getSource() == btn100) amount = 100;
        else if (ae.getSource() == btn500) amount = 500;
        else if (ae.getSource() == btn1000) amount = 1000;
        else if (ae.getSource() == btn2000) amount = 2000;
        else if (ae.getSource() == btn5000) amount = 5000;
        else if (ae.getSource() == btn10000) amount = 10000;

        try {
            // Check balance
            Conn conn = new Conn();
            ResultSet rs = conn.c.createStatement().executeQuery(
                "SELECT transaction_type, amount FROM bank_account WHERE card_number='" + cardNo + "'"
            );
            double balance = 0;
            while (rs.next()) {
                if (rs.getString("transaction_type").equalsIgnoreCase("Deposit"))
                    balance += rs.getDouble("amount");
                else
                    balance -= rs.getDouble("amount");
            }

            if (amount > balance) {
                JOptionPane.showMessageDialog(this, "Insufficient Balance!\nAvailable: Rs " + balance, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String query = "INSERT INTO bank_account (form_no, card_number, transaction_type, amount) VALUES('" +
                    formNo + "','" + cardNo + "','Withdrawal'," + amount + ")";
            conn.c.createStatement().executeUpdate(query);
            JOptionPane.showMessageDialog(this, "Rs " + (int)amount + " Withdrawn Successfully!\nPlease collect your cash.", "Success", JOptionPane.INFORMATION_MESSAGE);
            previousFrame.setVisible(true);
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
