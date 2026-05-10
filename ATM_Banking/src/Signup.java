package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JTextField nameField, fatherField, dobField, emailField, addressField, cityField, pinCodeField, stateField;
    JRadioButton maleBtn, femaleBtn, marriedBtn, unmarriedBtn, otherBtn;
    JButton nextBtn;
    String formNo;
    JFrame previousFrame;

    public Signup(JFrame prev) {
        this.previousFrame = prev;

        // Generate random form number
        Random rand = new Random();
        formNo = String.valueOf(1000 + rand.nextInt(9000));

        setTitle("NEW ACCOUNT APPLICATION FORM");
        setLayout(null);
        setSize(700, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // Bank Icon
        JLabel iconLabel = new JLabel("🏛");
        iconLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        iconLabel.setBounds(50, 20, 80, 70);
        add(iconLabel);

        // Title
        JLabel title = new JLabel("APPLICATION FORM NO. " + formNo);
        title.setFont(new Font("Raleway", Font.BOLD, 24));
        title.setBounds(150, 30, 500, 40);
        add(title);

        // Page Header
        JLabel pageHeader = new JLabel("Page 1: Personal Details");
        pageHeader.setFont(new Font("Raleway", Font.BOLD, 16));
        pageHeader.setHorizontalAlignment(SwingConstants.CENTER);
        pageHeader.setBounds(150, 80, 450, 30);
        add(pageHeader);

        // --- Form Fields ---
        int labelX = 70, fieldX = 250, fieldWidth = 380, rowH = 42, startY = 120;

        // Name
        addLabel("Name:", labelX, startY);
        nameField = addTextField(fieldX, startY, fieldWidth);

        // Father's Name
        addLabel("Father's Name:", labelX, startY + rowH);
        fatherField = addTextField(fieldX, startY + rowH, fieldWidth);

        // DOB
        addLabel("Date of Birth:", labelX, startY + rowH * 2);
        dobField = addTextField(fieldX, startY + rowH * 2, fieldWidth);

        // Gender
        addLabel("Gender:", labelX, startY + rowH * 3);
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        maleBtn.setBackground(Color.WHITE);
        femaleBtn.setBackground(Color.WHITE);
        maleBtn.setFont(new Font("Raleway", Font.PLAIN, 14));
        femaleBtn.setFont(new Font("Raleway", Font.PLAIN, 14));
        maleBtn.setBounds(fieldX, startY + rowH * 3, 80, 30);
        femaleBtn.setBounds(fieldX + 100, startY + rowH * 3, 100, 30);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        add(maleBtn);
        add(femaleBtn);

        // Email
        addLabel("Email Address:", labelX, startY + rowH * 4);
        emailField = addTextField(fieldX, startY + rowH * 4, fieldWidth);

        // Marital Status
        addLabel("Marital Status:", labelX, startY + rowH * 5);
        marriedBtn = new JRadioButton("Married");
        unmarriedBtn = new JRadioButton("Unmarried");
        otherBtn = new JRadioButton("Other");
        for (JRadioButton rb : new JRadioButton[]{marriedBtn, unmarriedBtn, otherBtn}) {
            rb.setBackground(Color.WHITE);
            rb.setFont(new Font("Raleway", Font.PLAIN, 14));
        }
        marriedBtn.setBounds(fieldX, startY + rowH * 5, 90, 30);
        unmarriedBtn.setBounds(fieldX + 100, startY + rowH * 5, 110, 30);
        otherBtn.setBounds(fieldX + 220, startY + rowH * 5, 80, 30);
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(marriedBtn);
        maritalGroup.add(unmarriedBtn);
        maritalGroup.add(otherBtn);
        add(marriedBtn);
        add(unmarriedBtn);
        add(otherBtn);

        // Address
        addLabel("Address:", labelX, startY + rowH * 6);
        addressField = addTextField(fieldX, startY + rowH * 6, fieldWidth);

        // City
        addLabel("City:", labelX, startY + rowH * 7);
        cityField = addTextField(fieldX, startY + rowH * 7, fieldWidth);

        // Pin Code
        addLabel("Pin Code:", labelX, startY + rowH * 8);
        pinCodeField = addTextField(fieldX, startY + rowH * 8, fieldWidth);

        // State
        addLabel("State:", labelX, startY + rowH * 9);
        stateField = addTextField(fieldX, startY + rowH * 9, fieldWidth);

        // Next Button
        nextBtn = new JButton("Next");
        nextBtn.setFont(new Font("Raleway", Font.BOLD, 14));
        nextBtn.setBackground(Color.BLACK);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setBounds(540, startY + rowH * 10 + 10, 90, 35);
        nextBtn.addActionListener(this);
        add(nextBtn);

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Raleway", Font.BOLD, 14));
        lbl.setBounds(x, y, 180, 30);
        add(lbl);
    }

    private JTextField addTextField(int x, int y, int width) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Raleway", Font.PLAIN, 14));
        tf.setBounds(x, y, width, 30);
        add(tf);
        return tf;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String name = nameField.getText().trim();
        String fatherName = fatherField.getText().trim();
        String dob = dobField.getText().trim();
        String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : "";
        String email = emailField.getText().trim();
        String marital = marriedBtn.isSelected() ? "Married" : unmarriedBtn.isSelected() ? "Unmarried" : otherBtn.isSelected() ? "Other" : "";
        String address = addressField.getText().trim();
        String city = cityField.getText().trim();
        String pinCode = pinCodeField.getText().trim();
        String state = stateField.getText().trim();

        if (name.isEmpty() || gender.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill required fields (Name, Gender, Email)!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Conn conn = new Conn();
            if (conn.c == null) {
                JOptionPane.showMessageDialog(this, "Database Connection Failed! Please check if MySQL is running and credentials are correct in Conn.java.", "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String query = "INSERT INTO signup (form_no, name, father_name, dob, gender, email, marital_status, address, city, pin_code, state) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            java.sql.PreparedStatement pstmt = conn.c.prepareStatement(query);
            pstmt.setString(1, formNo);
            pstmt.setString(2, name);
            pstmt.setString(3, fatherName);
            pstmt.setString(4, dob);
            pstmt.setString(5, gender);
            pstmt.setString(6, email);
            pstmt.setString(7, marital);
            pstmt.setString(8, address);
            pstmt.setString(9, city);
            pstmt.setString(10, pinCode);
            pstmt.setString(11, state);
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Page 1 Saved! Proceeding to Page 2.");
            new Signup2(formNo, this);
            this.setVisible(false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
