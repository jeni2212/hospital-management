package prj;



import java.sql.*;
import java.util.Scanner;

public class db {

    private static final String URL = "jdbc:mysql://localhost:3306/reg?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== HOSTEL ALLOCATION SYSTEM ===");
            System.out.println("1. Register Student");
            System.out.println("2. Submit Complaint");
            System.out.println("3. Make Payment");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  

            switch (choice) {
                case 1:
                    registerStudent(sc);
                    break;

                case 2:
                    submitComplaint(sc);
                    break;

                case 3:
                    processPayment(sc);
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // ------------------------ REGISTER STUDENT ----------------------------
    private static void registerStudent(Scanner sc) {

        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Gender (Male/Female): ");
            String gender = sc.nextLine();

            System.out.print("Enter Room Number: ");
            int roomNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Room Type (Single/Double/Triple): ");
            String roomType = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            // Load new MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO stu (name, age, gender, room_no, room_type, email, phone) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, gender);
            pstmt.setInt(4, roomNo);
            pstmt.setString(5, roomType);
            pstmt.setString(6, email);
            pstmt.setString(7, phone);

            pstmt.executeUpdate();

            // Update room status
            sql = "UPDATE rooms SET status='Occupied' WHERE room_no=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, roomNo);
            pstmt.executeUpdate();

            System.out.println("\n✔ Student Registered Successfully!");

            pstmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ------------------------ SUBMIT COMPLAINT ----------------------------
    private static void submitComplaint(Scanner sc) {

        try {
            System.out.print("Enter Complaint: ");
            String complaint = sc.nextLine();

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO complaints (complaint_text) VALUES (?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, complaint);
            pstmt.executeUpdate();

            System.out.println("\n✔ Complaint Submitted Successfully!");

            pstmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ------------------------ PAYMENT PROCESS ----------------------------
    private static void processPayment(Scanner sc) {

        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO payments (student_id, amount, payment_date) VALUES (?, ?, NOW())";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, id);
            pstmt.setDouble(2, amount);
            pstmt.executeUpdate();

            System.out.println("\n✔ Payment Successful!");

            pstmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
