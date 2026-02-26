import java.sql.*;
import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_lab";
        String user = "root";
        String password = "password"; // Use the password that worked for you

        // Using try-with-resources as per Unit-1 notes
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connection established (Secure Mode)!");
            System.out.print("Enter Student Name to search: ");
            String searchName = sc.nextLine();

            // Use ? as a placeholder for security
            String sql = "SELECT * FROM students WHERE name = ?";
            
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // Bind the user input to the first placeholder
                pstmt.setString(1, searchName);

                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    System.out.println("\n--- Student Found ---");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Marks: " + rs.getInt("marks"));
                    System.out.println("---------------------");
                } else {
                    System.out.println("No student found with the name: " + searchName);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}