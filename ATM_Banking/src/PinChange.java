package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField oldPinField, newPinField, confirmPinField;
    JButton changeBtn, backBtn;
    String formNo, cardNo;
    JFrame previousFrame;

    public PinChange(String formNo, String cardNo, JFrame prev) {
        this.formNo = formNo;
        this.cardNo = cardNo;
        this.previousFrame = prev;

        setTitle("ATM - PIN Change");
        setLayout(null);
        setSize(450, 370);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("CHANGE YOUR PIN");
        title.setFont(new Font("Raleway", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(0, 20, 450, 35);
        add(title);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 65, 390, 5);
        add(sep);

        // Old PIN
        addLabel("Current PIN:", 40, 90);
        oldPinField = addPasswordField(220, 90);

        // New PIN
        addLabel("New PIN (4-digit):", 40, 145);
        newPinField = addPasswordField(220, 145);

        // Confirm PIN
        addLabel("Confirm New PIN:", 40, 200);
        confirmPinField = addPasswordField(220, 200);

        changeBtn = new JButton("CHANGE PIN");
        changeBtn.setFont(new Font("Raleway", Font.BOLD, 13));
        changeBtn.setBackground(Color.BLACK);
        changeBtn.setForeground(Color.WHITE);
        changeBtn.setBounds(80, 275, 140, 35);
        changeBtn.addActionListener(this);
        add(changeBtn);

        backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Raleway", Font.BOLD, 13));
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.setBounds(240, 275, 120, 35);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Raleway", Font.BOLD, 14));
        lbl.setBounds(x, y, 180, 30);
        add(lbl);
    }

    private JPasswordField addPasswordField(int x, int y) {
        JPasswordField pf = new JPasswordField();
        pf.setFont(new Font("Raleway", Font.PLAIN, 15));
        pf.setBounds(x, y, 170, 30);
        add(pf);
        return pf;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            previousFrame.setVisible(true);
            this.dispose();
            return;
        }

        String oldPin = new String(oldPinField.getPassword()).trim();
        String newPin = new String(newPinField.getPassword()).trim();
        String confirmPin = new String(confirmPinField.getPassword()).trim();

        if (oldPin.isEmpty() || newPin.isEmpty() || confirmPin.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (newPin.length() != 4) {
            JOptionPane.showMessageDialog(this, "New PIN must be exactly 4 digits!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!newPin.equals(confirmPin)) {
            JOptionPane.showMessageDialog(this, "New PIN and Confirm PIN do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Conn conn = new Conn();
            // Verify old PIN
            java.sql.ResultSet rs = conn.c.createStatement().executeQuery(
                "SELECT * FROM signup3 WHERE card_number='" + cardNo + "' AND pin='" + oldPin + "'"
            );
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Current PIN is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Update PIN
            conn.c.createStatement().executeUpdate(
                "UPDATE signup3 SET pin='" + newPin + "' WHERE card_number='" + cardNo + "'"
            );
            JOptionPane.showMessageDialog(this, "PIN Changed Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            previousFrame.setVisible(true);
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
