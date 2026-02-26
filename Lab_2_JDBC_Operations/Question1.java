import java.sql.*; // The library the notification was talking about 

public class Question1 {
    public static void main(String[] args) {
        // Step 1: Connectivity [cite: 483, 488]
        String url = "jdbc:mysql://localhost:3306/jdbc_lab";
        String user = "root";
        String password = "password"; // Leave empty or enter your MySQL password

        // Best Practice: try-with-resources to close resources properly [cite: 488, 531]
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            
            System.out.println("Connection established to jdbc_lab!");

            // Step 2: Insertion - executeUpdate() 
            stmt.executeUpdate("INSERT INTO students (id, name, marks) VALUES (101, 'Asha', 88)");
            stmt.executeUpdate("INSERT INTO students (id, name, marks) VALUES (102, 'Ravi', 92)");
            stmt.executeUpdate("INSERT INTO students (id, name, marks) VALUES (103, 'Kabir', 79)");
            System.out.println("Three records inserted successfully.");

            // Step 3: Retrieval - executeQuery() 
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            // Step 4: ResultSet processing 
            System.out.println("\n--- Student Records ---");
            int totalRecords = 0; // Extension: counting records 
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Name: " + rs.getString("name") + 
                                   " | Marks: " + rs.getInt("marks"));
                totalRecords++;
            }
            System.out.println("-----------------------");
            System.out.println("Total records retrieved: " + totalRecords);

        } catch (SQLException e) {
            e.printStackTrace(); // Handle errors 
        }
    }
}