import java.io.*;
import java.net.*;
import java.util.HashMap;

public class Server1 {
    public static void main(String[] args) {
        // Requirement: Store student data in a HashMap 
        HashMap<String, String> studentData = new HashMap<>();
        studentData.put("ENR101", "Name: Asha | Program: B.Tech CSE | Semester: VI");
        studentData.put("ENR102", "Name: Ravi | Program: M.Tech CS | Semester: II");

        // Requirement: Use ServerSocket 
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server is listening on port 5000...");

            while (true) {
                // Requirement: Handle one client at a time 
                try (Socket socket = serverSocket.accept();
                     BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

                    System.out.println("Client connected.");
                    String enrollmentNo = reader.readLine();
                    
                    // Requirement: Return student details or handle invalid numbers 
                    String response = studentData.getOrDefault(enrollmentNo, "Error: Enrolment not found.");
                    writer.println(response);
                }
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}