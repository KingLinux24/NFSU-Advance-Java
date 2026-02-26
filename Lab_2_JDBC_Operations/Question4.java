import java.sql.*;

public class Question4 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_lab";
        String user = "root";
        String password = "password"; // Use your working password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // Step 1: Disable Auto-Commit to start a manual transaction
            conn.setAutoCommit(false);

            try (Statement stmt = conn.createStatement()) {
                System.out.println("Transaction started...");

                // Step 2: Deduct 500 from Student 101
                int rows1 = stmt.executeUpdate(
                    "UPDATE students SET wallet_balance = wallet_balance - 500 WHERE id = 101"
                );

                // Step 3: Add 500 to Institute Account
                int rows2 = stmt.executeUpdate(
                    "UPDATE institute_account SET balance = balance + 500"
                );

                // Step 4: Check if both succeeded
                if (rows1 > 0 && rows2 > 0) {
                    conn.commit(); // Save changes permanently
                    System.out.println("Fees paid successfully! Transaction Committed.");
                } else {
                    conn.rollback(); // Undo everything if someone wasn't found
                    System.out.println("Transaction failed: Student ID not found. Rolling back.");
                }

            } catch (SQLException e) {
                conn.rollback(); // Undo everything if a database error occurs
                System.out.println("Database error. Transaction Rolled Back: " + e.getMessage());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}