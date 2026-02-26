import java.io.*;
import java.net.*;

public class Server3 {
    public static void main(String[] args) {
        System.out.println("Multithreaded Calculator Server started on port 5002...");
        try (ServerSocket serverSocket = new ServerSocket(5002)) {
            while (true) {
                // Requirement: Handle multiple clients simultaneously [cite: 27]
                new CalcHandler(serverSocket.accept()).start();
            }
        } catch (IOException e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }
}

class CalcHandler extends Thread {
    private Socket socket;

    public CalcHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        System.out.println("Client connected for calculation.");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String input;
            while ((input = in.readLine()) != null) {
                // Expected format: "number1,number2,operation"
                String[] parts = input.split(",");
                if (parts.length != 3) {
                    out.println("Error: Invalid format. Use num1,num2,op");
                    continue;
                }

                try {
                    double num1 = Double.parseDouble(parts[0]);
                    double num2 = Double.parseDouble(parts[1]);
                    String op = parts[2];
                    double result = 0;

                    // Server-side business logic [cite: 31]
                    switch (op) {
                        case "+": result = num1 + num2; break;
                        case "-": result = num1 - num2; break;
                        case "*": result = num1 * num2; break;
                        case "/": 
                            if (num2 == 0) { out.println("Error: Division by zero"); continue; }
                            result = num1 / num2; 
                            break;
                        default:
                            out.println("Error: Unknown operator " + op);
                            continue;
                    }
                    out.println("Result: " + result);
                } catch (NumberFormatException e) {
                    out.println("Error: Please enter valid numbers.");
                }
            }
        } catch (IOException e) {
            System.out.println("Client disconnected.");
        }
    }
}