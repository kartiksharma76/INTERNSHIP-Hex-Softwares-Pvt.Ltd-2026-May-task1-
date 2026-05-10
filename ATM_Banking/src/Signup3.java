package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton savingBtn, currentBtn, fixedBtn, recurringBtn;
    JCheckBox atmCard, internet, mobile, email, cheque, eStatement;
    JCheckBox declaration;
    JButton submitBtn, cancelBtn;
    JLabel cardNoDisplay, pinDisplay;
    String formNo, cardNumber, pin;
    JFrame previousFrame;

    public Signup3(String formNo, JFrame prev) {
        this.formNo = formNo;
        this.previousFrame = prev;

        // Generate random card number and PIN
        Random rand = new Random();
        long cardLong = 1000000000000000L + (long)(rand.nextDouble() * 9000000000000000L);
        cardNumber = String.valueOf(cardLong);
        String displayCard = cardNumber.substring(0, 4) + "-" + cardNumber.substring(4, 8) + "-" + cardNumber.substring(8, 12) + "-" + cardNumber.substring(12);
        pin = String.format("%04d", rand.nextInt(10000));

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");
        setLayout(null);
        setSize(700, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // Bank Icon
        JLabel iconLabel = new JLabel("🏛");
        iconLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        iconLabel.setBounds(80, 20, 80, 70);
        add(iconLabel);

        // Form No top right
        JLabel formNoLabel = new JLabel("Form No: " + formNo);
        formNoLabel.setFont(new Font("Raleway", Font.BOLD, 14));
        formNoLabel.setBounds(580, 20, 150, 30);
        add(formNoLabel);

        // Page Header
        JLabel pageHeader = new JLabel("Page 3: Account Details");
        pageHeader.setFont(new Font("Raleway", Font.BOLD, 22));
        pageHeader.setBounds(200, 35, 400, 40);
        add(pageHeader);

        // Account Type
        JLabel acTypeLabel = new JLabel("Account Type:");
        acTypeLabel.setFont(new Font("Raleway", Font.BOLD, 16));
        acTypeLabel.setBounds(80, 100, 200, 30);
        add(acTypeLabel);

        savingBtn = makeRadio("Saving Account", 80, 140);
        fixedBtn = makeRadio("Fixed Deposit Account", 350, 140);
        currentBtn = makeRadio("Current Account", 80, 175);
        recurringBtn = makeRadio("Recurring Deposit Account", 350, 175);

        ButtonGroup acGroup = new ButtonGroup();
        for (JRadioButton rb : new JRadioButton[]{savingBtn, fixedBtn, currentBtn, recurringBtn})
            acGroup.add(rb);
        savingBtn.setSelected(true);

        // Card Number Display
        JLabel cnLabel = new JLabel("Card Number:");
        cnLabel.setFont(new Font("Raleway", Font.BOLD, 14));
        cnLabel.setBounds(80, 230, 180, 30);

        JLabel cnSubLabel = new JLabel("(Your 16-digit Card number)");
        cnSubLabel.setFont(new Font("Raleway", Font.PLAIN, 11));
        cnSubLabel.setBounds(80, 250, 220, 20);

        cardNoDisplay = new JLabel(displayCard);
        cardNoDisplay.setFont(new Font("Raleway", Font.BOLD, 14));
        cardNoDisplay.setBounds(320, 230, 320, 30);

        JLabel cardNote = new JLabel("It would appear on ATM Card/Cheque Book and Statements");
        cardNote.setFont(new Font("Raleway", Font.PLAIN, 11));
        cardNote.setBounds(320, 250, 400, 20);

        add(cnLabel);
        add(cnSubLabel);
        add(cardNoDisplay);
        add(cardNote);

        // PIN Display
        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setFont(new Font("Raleway", Font.BOLD, 14));
        pinLabel.setBounds(80, 290, 80, 30);

        JLabel pinSubLabel = new JLabel("(4-digit password)");
        pinSubLabel.setFont(new Font("Raleway", Font.PLAIN, 11));
        pinSubLabel.setBounds(80, 310, 160, 20);

        pinDisplay = new JLabel("XXXX");
        pinDisplay.setFont(new Font("Raleway", Font.BOLD, 14));
        pinDisplay.setBounds(320, 290, 100, 30);

        add(pinLabel);
        add(pinSubLabel);
        add(pinDisplay);

        // Services Required
        JLabel servicesLabel = new JLabel("Services Required:");
        servicesLabel.setFont(new Font("Raleway", Font.BOLD, 16));
        servicesLabel.setBounds(80, 345, 220, 30);
        add(servicesLabel);

        atmCard = makeCheckBox("ATM CARD", 80, 385);
        internet = makeCheckBox("Internet Banking", 350, 385);
        mobile = makeCheckBox("Mobile Banking", 80, 425);
        email = makeCheckBox("EMAIL Alerts", 350, 425);
        cheque = makeCheckBox("Cheque Book", 80, 465);
        eStatement = makeCheckBox("E-Statement", 350, 465);

        // Declaration
        declaration = new JCheckBox("I hereby declares that the above entered details correct to the best of my knowledge.");
        declaration.setFont(new Font("Raleway", Font.PLAIN, 12));
        declaration.setBackground(Color.WHITE);
        declaration.setBounds(50, 515, 600, 30);
        add(declaration);

        // Buttons
        submitBtn = new JButton("Submit");
        submitBtn.setFont(new Font("Raleway", Font.BOLD, 14));
        submitBtn.setBackground(Color.BLACK);
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setBounds(180, 560, 120, 35);
        submitBtn.addActionListener(this);
        add(submitBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font("Raleway", Font.BOLD, 14));
        cancelBtn.setBackground(Color.BLACK);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setBounds(340, 560, 120, 35);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        setVisible(true);
    }

    private JRadioButton makeRadio(String text, int x, int y) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(new Font("Raleway", Font.PLAIN, 14));
        rb.setBackground(Color.WHITE);
        rb.setBounds(x, y, 250, 30);
        add(rb);
        return rb;
    }

    private JCheckBox makeCheckBox(String text, int x, int y) {
        JCheckBox cb = new JCheckBox(text);
        cb.setFont(new Font("Raleway", Font.PLAIN, 14));
        cb.setBackground(Color.WHITE);
        cb.setBounds(x, y, 200, 30);
        add(cb);
        return cb;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == cancelBtn) {
            this.dispose();
            if (previousFrame != null) previousFrame.setVisible(true);
            return;
        }

        if (ae.getSource() == submitBtn) {
            if (!declaration.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please accept the declaration!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String accountType = savingBtn.isSelected() ? "Saving Account" :
                    currentBtn.isSelected() ? "Current Account" :
                    fixedBtn.isSelected() ? "Fixed Deposit Account" : "Recurring Deposit Account";

            StringBuilder facilities = new StringBuilder();
            if (atmCard.isSelected()) facilities.append("ATM Card, ");
            if (internet.isSelected()) facilities.append("Internet Banking, ");
            if (mobile.isSelected()) facilities.append("Mobile Banking, ");
            if (email.isSelected()) facilities.append("Email Alerts, ");
            if (cheque.isSelected()) facilities.append("Cheque Book, ");
            if (eStatement.isSelected()) facilities.append("E-Statement, ");
            String facilityStr = facilities.length() > 0 ? facilities.substring(0, facilities.length() - 2) : "None";

            try {
                Conn conn = new Conn();
                if (conn.c == null) {
                    JOptionPane.showMessageDialog(this, "Database Connection Failed! Please check if MySQL is running and credentials are correct in Conn.java.", "Database Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String query = "INSERT INTO signup3 (form_no, account_type, card_number, pin, facility) VALUES (?, ?, ?, ?, ?)";
                java.sql.PreparedStatement pstmt = conn.c.prepareStatement(query);
                pstmt.setString(1, formNo);
                pstmt.setString(2, accountType);
                pstmt.setString(3, cardNumber);
                pstmt.setString(4, pin);
                pstmt.setString(5, facilityStr);
                
                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(this,
                    "Account Created Successfully!\n\n" +
                    "Form No: " + formNo + "\n" +
                    "Card Number: " + cardNoDisplay.getText() + "\n" +
                    "PIN: " + pin + "\n\n" +
                    "Please note your Card Number and PIN to login!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

                this.dispose();
                // Return to login
                new Login();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
