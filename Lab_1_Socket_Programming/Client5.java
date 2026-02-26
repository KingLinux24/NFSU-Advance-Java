import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client5 {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5004);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {

            String fromServer;
            while ((fromServer = in.readLine()) != null) {
                if (fromServer.startsWith("QUESTION:")) {
                    System.out.println(fromServer);
                    System.out.print("Your Answer: ");
                    out.println(sc.nextLine());
                } else if (fromServer.startsWith("FINAL_SCORE:")) {
                    System.out.println("\n--- Quiz Over ---");
                    System.out.println("Result: " + fromServer.substring(12));
                    break;
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}