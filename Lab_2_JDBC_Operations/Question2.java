import java.sql.*;
import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/jdbc_lab";
        String user = "root";
        String password = "password"; // Update with your MySQL password

        // Using try-with-resources as per Unit-1 notes (Item 1.7.2)
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connection established successfully!");
            System.out.print("Enter Student ID to modify: ");
            int id = sc.nextInt();

            // Step 1: Check if the student exists (Requirement from Assignment)
            ResultSet rs = stmt.executeQuery("SELECT * FROM students WHERE id = " + id);

            if (rs.next()) {
                System.out.println("Student Found: " + rs.getString("name") + " | Current Marks: " + rs.getInt("marks"));
                System.out.println("\nSelect an option:");
                System.out.println("1. Update Marks");
                System.out.println("2. Delete Student Record");
                int choice = sc.nextInt();

                if (choice == 1) {
                    // Update Operation
                    System.out.print("Enter new marks: ");
                    int newMarks = sc.nextInt();
                    String updateQuery = "UPDATE students SET marks = " + newMarks + " WHERE id = " + id;
                    stmt.executeUpdate(updateQuery);
                    System.out.println("Marks updated successfully!");
                } else if (choice == 2) {
                    // Delete Operation
                    String deleteQuery = "DELETE FROM students WHERE id = " + id;
                    stmt.executeUpdate(deleteQuery);
                    System.out.println("Student record deleted successfully!");
                } else {
                    System.out.println("Invalid choice.");
                }
            } else {
                System.out.println("Error: Student with ID " + id + " does not exist.");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}