package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Signup2 extends JFrame implements ActionListener {

    JComboBox<String> religionBox, categoryBox, incomeBox, educationBox, occupationBox;
    JTextField panField, aadharField;
    JRadioButton seniorYes, seniorNo, existingYes, existingNo;
    JButton nextBtn;
    String formNo;
    JFrame previousFrame;

    public Signup2(String formNo, JFrame prev) {
        this.formNo = formNo;
        this.previousFrame = prev;

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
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
        JLabel pageHeader = new JLabel("Page 2: Additional Details");
        pageHeader.setFont(new Font("Raleway", Font.BOLD, 22));
        pageHeader.setBounds(200, 35, 400, 40);
        add(pageHeader);

        int labelX = 70, fieldX = 280, rowH = 48, startY = 100;

        // Religion
        addLabel("Religion:", labelX, startY);
        religionBox = addComboBox(new String[]{"Hindu", "Muslim", "Christian", "Sikh", "Buddhist", "Other"}, fieldX, startY);

        // Category
        addLabel("Category:", labelX, startY + rowH);
        categoryBox = addComboBox(new String[]{"General", "OBC", "SC", "ST", "Other"}, fieldX, startY + rowH);

        // Income
        addLabel("Income:", labelX, startY + rowH * 2);
        incomeBox = addComboBox(new String[]{"Null", "Below 1 Lakh", "1-5 Lakh", "5-10 Lakh", "Above 10 Lakh"}, fieldX, startY + rowH * 2);

        // Educational Qualification
        addLabel("Educational\nQualification:", labelX, startY + rowH * 3);
        educationBox = addComboBox(new String[]{"Graduate", "Post Graduate", "10th", "12th", "Below 10th", "Other"}, fieldX, startY + rowH * 3);

        // Occupation
        addLabel("Occupation:", labelX, startY + rowH * 4);
        occupationBox = addComboBox(new String[]{"Self-Employed", "Salaried", "Business", "Student", "Retired", "Other"}, fieldX, startY + rowH * 4);

        // PAN Number
        addLabel("PAN Number:", labelX, startY + rowH * 5);
        panField = addTextField(fieldX, startY + rowH * 5, 250);

        // Aadhar Number
        addLabel("Aadhar Number:", labelX, startY + rowH * 6);
        aadharField = addTextField(fieldX, startY + rowH * 6, 250);

        // Senior Citizen
        addLabel("Senior Citizen:", labelX, startY + rowH * 7);
        seniorYes = new JRadioButton("Yes");
        seniorNo = new JRadioButton("No");
        styleRadio(seniorYes, fieldX, startY + rowH * 7);
        styleRadio(seniorNo, fieldX + 100, startY + rowH * 7);
        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(seniorYes);
        seniorGroup.add(seniorNo);
        add(seniorYes);
        add(seniorNo);

        // Existing Account
        addLabel("Existing Account:", labelX, startY + rowH * 8);
        existingYes = new JRadioButton("Yes");
        existingNo = new JRadioButton("No");
        styleRadio(existingYes, fieldX, startY + rowH * 8);
        styleRadio(existingNo, fieldX + 100, startY + rowH * 8);
        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(existingYes);
        existingGroup.add(existingNo);
        add(existingYes);
        add(existingNo);

        // Next Button
        nextBtn = new JButton("Next");
        nextBtn.setFont(new Font("Raleway", Font.BOLD, 14));
        nextBtn.setBackground(Color.BLACK);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setBounds(540, startY + rowH * 9 + 10, 90, 35);
        nextBtn.addActionListener(this);
        add(nextBtn);

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel("<html>" + text.replace("\n", "<br>") + "</html>");
        lbl.setFont(new Font("Raleway", Font.BOLD, 14));
        lbl.setBounds(x, y, 200, 40);
        add(lbl);
    }

    private JComboBox<String> addComboBox(String[] items, int x, int y) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(new Font("Raleway", Font.PLAIN, 13));
        cb.setBounds(x, y, 280, 30);
        add(cb);
        return cb;
    }

    private JTextField addTextField(int x, int y, int width) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Raleway", Font.PLAIN, 14));
        tf.setBounds(x, y, width, 30);
        add(tf);
        return tf;
    }

    private void styleRadio(JRadioButton rb, int x, int y) {
        rb.setBackground(Color.WHITE);
        rb.setFont(new Font("Raleway", Font.PLAIN, 14));
        rb.setBounds(x, y, 80, 30);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String religion = (String) religionBox.getSelectedItem();
        String category = (String) categoryBox.getSelectedItem();
        String income = (String) incomeBox.getSelectedItem();
        String education = (String) educationBox.getSelectedItem();
        String occupation = (String) occupationBox.getSelectedItem();
        String pan = panField.getText().trim();
        String aadhar = aadharField.getText().trim();
        String senior = seniorYes.isSelected() ? "Yes" : seniorNo.isSelected() ? "No" : "";
        String existing = existingYes.isSelected() ? "Yes" : existingNo.isSelected() ? "No" : "";

        if (pan.isEmpty() || aadhar.isEmpty() || senior.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Conn conn = new Conn();
            if (conn.c == null) {
                JOptionPane.showMessageDialog(this, "Database Connection Failed! Please check if MySQL is running and credentials are correct in Conn.java.", "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String query = "INSERT INTO signup2 (form_no, religion, category, income, education, occupation, pan_number, aadhar_number, senior_citizen, existing_account) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            java.sql.PreparedStatement pstmt = conn.c.prepareStatement(query);
            pstmt.setString(1, formNo);
            pstmt.setString(2, religion);
            pstmt.setString(3, category);
            pstmt.setString(4, income);
            pstmt.setString(5, education);
            pstmt.setString(6, occupation);
            pstmt.setString(7, pan);
            pstmt.setString(8, aadhar);
            pstmt.setString(9, senior);
            pstmt.setString(10, existing);
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Page 2 Saved! Proceeding to Page 3.");
            new Signup3(formNo, this);
            this.setVisible(false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
