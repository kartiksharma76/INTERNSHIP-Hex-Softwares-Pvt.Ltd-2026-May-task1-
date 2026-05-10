package src;

import javax.swing.*;
import java.awt.*;

public class ATMHelper {

    public static JPanel createATMBody(JFrame frame, JButton mainActionBtn, JTextField inputField, String cardNo) {
        JPanel panel = new JPanel(null);
        panel.setBounds(30, 20, 1030, 620);
        panel.setBackground(new Color(180, 180, 180));
        panel.setBorder(BorderFactory.createRaisedBevelBorder());

        addRightPanel(panel, frame, cardNo);
        addKeypad(panel, frame, mainActionBtn, inputField);
        addCashSlot(panel, frame);
        addSideButtons(panel);

        return panel;
    }

    static void addRightPanel(JPanel parent, JFrame frame, String cardNo) {
        JPanel rp = new JPanel(null);
        rp.setBounds(760, 40, 230, 560);
        rp.setBackground(new Color(180, 180, 180));
        parent.add(rp);

        // RECEIPT slot
        JButton receiptSlot = new JButton("RECEIPT");
        receiptSlot.setBounds(10, 20, 200, 60);
        receiptSlot.setBackground(new Color(80, 80, 80));
        receiptSlot.setForeground(Color.WHITE);
        receiptSlot.setFont(new Font("Arial", Font.BOLD, 14));
        receiptSlot.setFocusable(false);
        receiptSlot.addActionListener(e -> {
            if (cardNo != null && !cardNo.isEmpty()) {
                new Receipt(cardNo);
            } else {
                JOptionPane.showMessageDialog(frame, "Please login first to generate a receipt.");
            }
        });
        rp.add(receiptSlot);

        // CARD slot
        JButton cardSlot = new JButton("CARD");
        cardSlot.setBounds(10, 120, 200, 60);
        cardSlot.setBackground(new Color(80, 80, 80));
        cardSlot.setForeground(Color.WHITE);
        cardSlot.setFont(new Font("Arial", Font.BOLD, 14));
        cardSlot.setFocusable(false);
        cardSlot.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Card Ejected. Thank you!");
            frame.dispose();
            new Login();
        });
        rp.add(cardSlot);

        JPanel cardSlotIn = new JPanel();
        cardSlotIn.setBounds(20, 182, 160, 60);
        cardSlotIn.setBackground(new Color(100, 90, 80));
        rp.add(cardSlotIn);

        JPanel finger = new JPanel();
        finger.setBounds(40, 280, 120, 100);
        finger.setBackground(new Color(140, 140, 140));
        rp.add(finger);

        JPanel camera = new JPanel();
        camera.setBounds(80, 420, 50, 50);
        camera.setBackground(Color.BLACK);
        rp.add(camera);
    }

    static void addKeypad(JPanel parent, JFrame frame, JButton mainActionBtn, JTextField inputField) {
        JPanel keypad = new JPanel(new GridLayout(4, 3, 4, 4));
        keypad.setBounds(200, 550, 300, 50);
        keypad.setBackground(new Color(150, 150, 150));
        for (String k : new String[]{"1","2","3","4","5","6","7","8","9","*","0","#"}) {
            JButton kb = new JButton(k);
            kb.setBackground(new Color(210, 210, 210));
            kb.addActionListener(e -> {
                if (inputField != null) inputField.setText(inputField.getText() + k);
            });
            keypad.add(kb);
        }
        parent.add(keypad);

        JPanel funcKeys = new JPanel(new GridLayout(1, 3, 4, 0));
        funcKeys.setBounds(510, 550, 190, 50);
        funcKeys.setBackground(new Color(150, 150, 150));
        String[] labels = {"CANCEL", "CLEAR", "ENTER"};
        Color[] colors = {Color.RED, Color.YELLOW, Color.GREEN};
        for (int i = 0; i < 3; i++) {
            JButton fb = new JButton(labels[i]);
            fb.setBackground(colors[i]);
            fb.setFont(new Font("Arial", Font.BOLD, 10));
            if (labels[i].equals("CANCEL")) {
                fb.addActionListener(e -> { frame.dispose(); new Login(); });
            } else if (labels[i].equals("CLEAR")) {
                fb.addActionListener(e -> { if (inputField != null) inputField.setText(""); });
            } else if (labels[i].equals("ENTER")) {
                fb.addActionListener(e -> { if (mainActionBtn != null) mainActionBtn.doClick(); });
            }
            funcKeys.add(fb);
        }
        parent.add(funcKeys);
    }

    static void addCashSlot(JPanel parent, JFrame frame) {
        JButton cashSlot = new JButton("CASH SLOT");
        cashSlot.setBounds(200, 490, 250, 45);
        cashSlot.setBackground(new Color(80, 80, 80));
        cashSlot.setForeground(Color.WHITE);
        cashSlot.setFont(new Font("Arial", Font.BOLD, 13));
        cashSlot.setFocusable(false);
        cashSlot.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Please collect your cash!"));
        parent.add(cashSlot);
    }

    static void addSideButtons(JPanel parent) {
        for (int i = 0; i < 4; i++) {
            JButton l = new JButton(">");
            l.setBounds(20, 120 + i * 65, 55, 45);
            l.setBackground(new Color(160, 160, 160));
            parent.add(l);

            JButton r = new JButton("<");
            r.setBounds(685, 120 + i * 65, 55, 45);
            r.setBackground(new Color(160, 160, 160));
            parent.add(r);
        }
    }

    public static void addSideButtonsInteractions(JPanel parent, JButton l1, JButton r1, JButton l2, JButton r2, JButton l3, JButton r3, JButton r4) {
        Component[] components = parent.getComponents();
        int lIdx = 1, rIdx = 1;
        for (Component c : components) {
            if (c instanceof JButton) {
                JButton b = (JButton) c;
                if (b.getText().equals(">")) {
                    if (lIdx == 1 && l1 != null) b.addActionListener(e -> l1.doClick());
                    if (lIdx == 2 && l2 != null) b.addActionListener(e -> l2.doClick());
                    if (lIdx == 3 && l3 != null) b.addActionListener(e -> l3.doClick());
                    lIdx++;
                } else if (b.getText().equals("<")) {
                    if (rIdx == 1 && r1 != null) b.addActionListener(e -> r1.doClick());
                    if (rIdx == 2 && r2 != null) b.addActionListener(e -> r2.doClick());
                    if (rIdx == 3 && r3 != null) b.addActionListener(e -> r3.doClick());
                    if (rIdx == 4 && r4 != null) b.addActionListener(e -> r4.doClick());
                    rIdx++;
                }
            }
        }
    }
}
