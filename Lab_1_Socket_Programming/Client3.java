import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client3 {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5002);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connected to Calculator Server.");
            
            while (true) {
                System.out.println("\n--- Menu ---");
                System.out.println("Enter operation (Example: 10,5,+) or type 'exit' to quit:");
                System.out.print("> ");
                String input = sc.nextLine();

                if (input.equalsIgnoreCase("exit")) break;

                // Send numbers and operation to server [cite: 24]
                out.println(input);

                // Receive and display result
                System.out.println("Server Response: " + in.readLine());
            }
        } catch (IOException e) {
            System.err.println("Client Error: " + e.getMessage());
        }
    }
}