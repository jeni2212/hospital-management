package prj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistrationStep2 extends JFrame {
    JTextField roomField, contactField;
    JButton submitButton;
    String name;
    int age;

    public RegistrationStep2(String name, int age) {
        this.name = name;
        this.age = age;

        setTitle("Step 2: Room & Contact");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        JLabel roomLabel = new JLabel("Room No:");
        roomField = new JTextField();
        
        JLabel contactLabel = new JLabel("Contact:");
        contactField = new JTextField();
        
        submitButton = new JButton("Submit");

        add(roomLabel);
        add(roomField);
        add(contactLabel);
        add(contactField);
        add(new JLabel());  // Empty space
        add(submitButton);

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int roomNo = Integer.parseInt(roomField.getText());
                String contact = contactField.getText();
                saveToDatabase(name, age, roomNo, contact);
                JOptionPane.showMessageDialog(null, "Registration Successful!");
                dispose();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void saveToDatabase(String name, int age, int roomNo, String contact) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "INSERT INTO students (name, age, room_no, contact) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setInt(3, roomNo);
            pst.setString(4, contact);
            pst.executeUpdate();
            pst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
