package prj;

import java.sql.*;
import java.util.Scanner;

public class db1 {

    private static final String URL = "jdbc:mysql://localhost:3306/crud_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== CRUD MENU (MySQL) ===");
            System.out.println("1. Create (Add Data)");
            System.out.println("2. Read (Show Data)");
            System.out.println("3. Update (Modify Data)");
            System.out.println("4. Delete (Remove Data)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = getValidInt();

            switch (choice) {
                case 1: createData(); break;
                case 2: readData(); break;
                case 3: updateData(); break;
                case 4: deleteData(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // Validate integer input
    public static int getValidInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    // Connect to DB
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // CREATE
    public static void createData() {
        sc.nextLine();
        System.out.print("Enter data to add: ");
        String data = sc.nextLine();

        String query = "INSERT INTO data_table(info) VALUES(?)";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, data);
            stmt.executeUpdate();
            System.out.println("Data added successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // READ
    public static void readData() {
        String query = "SELECT * FROM data_table";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n--- Current Data ---");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(rs.getInt("id") + ". " + rs.getString("info"));
            }

            if (!found) System.out.println("No data available.");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // UPDATE
    public static void updateData() {
        readData();
        System.out.print("Enter ID to update: ");
        int id = getValidInt();

        sc.nextLine();
        System.out.print("Enter new data: ");
        String newData = sc.nextLine();

        String query = "UPDATE data_table SET info=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, newData);
            stmt.setInt(2, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Data updated successfully!");
            } else {
                System.out.println("Invalid ID!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // DELETE
    public static void deleteData() {
        readData();
        System.out.print("Enter ID to delete: ");
        int id = getValidInt();

        String query = "DELETE FROM data_table WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Data deleted successfully!");
            } else {
                System.out.println("Invalid ID!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
