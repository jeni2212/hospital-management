package prj;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class HosteAllocationSystem extends JFrame {
    private JTextField txtName;
    private JTextField txtAge;
    private JTextField txtEmail;
    private JTextField txtPhone; 
    private JTextField txtRoomNo;
    private JTextField txtAmount;
    private JComboBox<String> genderCombo;
    private JComboBox<String> roomTypeCombo;
    private JTextArea txtComplaint;
    private JButton btnRegister;
    private JButton btnExit;
    private JButton btnSubmitComplaint;
    private JButton btnPay;

    private static final String URL = "jdbc:mysql://localhost:3306/student";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public HosteAllocationSystem () {
        setTitle("Hostel Allocation ");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(11, 2, 5, 5));
        getContentPane().setBackground(new Color(230, 240, 250));

        
        addLabel("    Name:");
        txtName = new JTextField();
        add(txtName);

        addLabel("    Age:");
        txtAge = new JTextField();
        add(txtAge);

        addLabel("   Gender:");
        genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
        add(genderCombo);

        addLabel("   Room No:");
        txtRoomNo = new JTextField();
        add(txtRoomNo);

        addLabel("   Room Type:");
        roomTypeCombo = new JComboBox<>(new String[]{"Single", "Double", "Triple"});
        add(roomTypeCombo);

        addLabel("Email:");
        txtEmail = new JTextField();
        add(txtEmail);

        addLabel("Phone:");
        txtPhone = new JTextField();
        add(txtPhone);

        addLabel("Amount (Payment):");
        txtAmount = new JTextField();
        add(txtAmount);

        addLabel("Complaint:");
        txtComplaint = new JTextArea(3, 20);
        txtComplaint.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(new JScrollPane(txtComplaint));

        btnRegister = createButton("Register", new Color(50, 205, 50));
        btnRegister.addActionListener(e -> registerStudent());
        add(btnRegister);

        btnSubmitComplaint = createButton("Submit Complaint", new Color(255, 165, 0));
        btnSubmitComplaint.addActionListener(e -> submitComplaint());
        add(btnSubmitComplaint);

        btnPay = createButton("Make Payment", new Color(70, 130, 180));
        btnPay.addActionListener(e -> processPayment());
        add(btnPay);

        btnExit = createButton("Exit", new Color(220, 20, 60));
        btnExit.addActionListener(e -> System.exit(0));
        add(btnExit);

        setVisible(true);
    }

    private void registerStudent() {
        String name = txtName.getText();
        String age = txtAge.getText();
        String gender = (String) genderCombo.getSelectedItem();
        String roomNo = txtRoomNo.getText();
        String roomType = (String) roomTypeCombo.getSelectedItem();
        String email = txtEmail.getText();
        String phone = txtPhone.getText();

        if (name.isEmpty() || age.isEmpty() || roomNo.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO stu (name, age, gender, room_no, room_type, email, phone) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, Integer.parseInt(age));
            pstmt.setString(3, gender);
            pstmt.setInt(4, Integer.parseInt(roomNo));
            pstmt.setString(5, roomType);
            pstmt.setString(6, email);
            pstmt.setString(7, phone);
            pstmt.executeUpdate();

            sql = "UPDATE rooms SET status = 'Occupied' WHERE room_no = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(roomNo));
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Registered Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void submitComplaint() {
        String complaint = txtComplaint.getText();
        if (complaint.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a complaint!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "INSERT INTO complaints (complaint_text) VALUES (?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, complaint);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Complaint Submitted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            txtComplaint.setText("");
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void processPayment() {
        String amount = txtAmount.getText();
        if (amount.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an amount!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "INSERT INTO payments (student_id, amount, payment_date) VALUES (?, ?, NOW())";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, 1); 
            pstmt.setDouble(2, Double.parseDouble(amount));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Payment Processed Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            txtAmount.setText("");
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtAge.setText("");
        txtRoomNo.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtComplaint.setText("");
        txtAmount.setText("");
    }

    private void addLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        add(label);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }

    public static void main(String[] args) {
        new HosteAllocationSystem();
    }
}