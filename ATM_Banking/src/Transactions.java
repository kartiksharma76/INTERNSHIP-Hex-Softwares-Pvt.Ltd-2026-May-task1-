package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    String formNo, cardNo;
    JButton depositBtn, withdrawBtn, fastCashBtn, miniStatementBtn, pinChangeBtn, balanceBtn, exitBtn;

    public Transactions(String formNo, String cardNo) {
        this.formNo = formNo;
        this.cardNo = cardNo;

        setTitle("ATM - Transaction Menu");
        setLayout(null);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // === ATM Machine Background ===
        getContentPane().setBackground(new Color(150, 150, 150));

        // Use ATMHelper for hardware (slots, keypad, etc.)
        JPanel atmBody = ATMHelper.createATMBody(this, null, null, cardNo);
        add(atmBody);

        // Screen (The display part)
        JPanel screen = new JPanel(null);
        screen.setBounds(80, 50, 600, 420);
        screen.setBackground(Color.BLACK);
        screen.setBorder(BorderFactory.createLoweredBevelBorder());
        atmBody.add(screen);

        JLabel welcomeLabel = new JLabel("PLEASE SELECT YOUR TRANSACTION");
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Raleway", Font.BOLD, 16));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setBounds(0, 40, 600, 30);
        screen.add(welcomeLabel);

        // === Transaction Buttons (on screen) ===
        depositBtn = makeScreenButton("DEPOSIT", 50, 100);
        withdrawBtn = makeScreenButton("CASH WITHDRAWAL", 290, 100);
        fastCashBtn = makeScreenButton("FAST CASH", 50, 155);
        miniStatementBtn = makeScreenButton("MINI STATEMENT", 290, 155);
        pinChangeBtn = makeScreenButton("PIN CHANGE", 50, 210);
        balanceBtn = makeScreenButton("BALANCE ENQUIRY", 290, 210);
        exitBtn = makeScreenButton("EXIT", 170, 270);

        screen.add(depositBtn);
        screen.add(withdrawBtn);
        screen.add(fastCashBtn);
        screen.add(miniStatementBtn);
        screen.add(pinChangeBtn);
        screen.add(balanceBtn);
        screen.add(exitBtn);

        // Side buttons mapping (handled by ATMHelper default mapping logic in the future, 
        // but for now we manually add listeners to the buttons created in Transactions)
        // Actually, we can just call ATMHelper and it will handle the basics.
        // For specific mapping, we'll keep the side button logic in Transactions but cleaner.
        ATMHelper.addSideButtonsInteractions(atmBody, depositBtn, withdrawBtn, fastCashBtn, miniStatementBtn, pinChangeBtn, balanceBtn, exitBtn);

        setVisible(true);
    }

    private JButton makeScreenButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setBounds(x, y, 200, 40);
        btn.addActionListener(this);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String cmd = ((JButton) ae.getSource()).getText();
        switch (cmd) {
            case "DEPOSIT":
                new Deposit(formNo, cardNo, this);
                this.setVisible(false);
                break;
            case "CASH WITHDRAWAL":
                new Withdrawal(formNo, cardNo, this);
                this.setVisible(false);
                break;
            case "FAST CASH":
                new FastCash(formNo, cardNo, this);
                this.setVisible(false);
                break;
            case "MINI STATEMENT":
                new MiniStatement(formNo, cardNo, this);
                this.setVisible(false);
                break;
            case "PIN CHANGE":
                new PinChange(formNo, cardNo, this);
                this.setVisible(false);
                break;
            case "BALANCE ENQUIRY":
                new BalanceEnquiry(formNo, cardNo, this);
                this.setVisible(false);
                break;
            case "EXIT":
                JOptionPane.showMessageDialog(this, "Thank you for using our ATM!\nPlease collect your card.", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
                new Login();
                this.dispose();
                break;
        }
    }
}
