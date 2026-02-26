import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client1 {
    public static void main(String[] args) {
        // Requirement: Use Socket to connect to server 
        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner sc = new Scanner(System.in)) {

            // Requirement: Client sends a student enrolment number 
            System.out.print("Enter Student Enrolment Number: ");
            String enrNo = sc.nextLine();
            writer.println(enrNo);

            // Receive details from server
            String response = reader.readLine();
            System.out.println("Server Response: " + response);

        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
        }
    }
}