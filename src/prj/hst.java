package prj;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class hst extends JFrame {
    private JTextField txtName, txtAge, txtEmail, txtPhone, txtRoomNo, txtComplient;
    private JComboBox<String> genderCombo;
    private JButton btnRegister, btnExit;

    private static final String URL = "jdbc:mysql://localhost:3306/student";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public hst() {
        setTitle("Hostel Student Registration");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Creating Form Panel
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        formPanel.add(txtAge);

        formPanel.add(new JLabel("Gender:"));
        genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
        formPanel.add(genderCombo);

        formPanel.add(new JLabel("Room No:"));
        txtRoomNo = new JTextField();
        formPanel.add(txtRoomNo);

        formPanel.add(new JLabel("Complaint:"));
        txtComplient = new JTextField();
        formPanel.add(txtComplient);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        add(formPanel, BorderLayout.CENTER);

        // Button Panel for Alignment
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnRegister = new JButton("Register");
        btnExit = new JButton("Exit");

        buttonPanel.add(btnRegister);
        buttonPanel.add(btnExit);
        add(buttonPanel, BorderLayout.SOUTH);

        btnRegister.addActionListener(e -> registerStudent());
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void registerStudent() {
        String name = txtName.getText().trim();
        String age = txtAge.getText().trim();
        String gender = (String) genderCombo.getSelectedItem();
        String roomNo = txtRoomNo.getText().trim();
        String complaint = txtComplient.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();

        if (name.isEmpty() || age.isEmpty() || roomNo.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO stu (name, age, gender, room_no, complaint, email, phone) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, name);
            pstmt.setInt(2, Integer.parseInt(age));
            pstmt.setString(3, gender);
            pstmt.setInt(4, Integer.parseInt(roomNo));
            pstmt.setString(5, complaint);
            pstmt.setString(6, email);
            pstmt.setString(7, phone);

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Registered Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            conn.close();

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "JDBC Driver Not Found!", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error! " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age and Room No must be numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtAge.setText("");
        txtRoomNo.setText("");
        txtComplient.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
    }

    public static void main(String[] args) {
        new HostelManagementSystem();
    }
}
