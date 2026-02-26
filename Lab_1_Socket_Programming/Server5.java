import java.io.*;
import java.net.*;

public class Server5 {
    public static void main(String[] args) {
        System.out.println("Quiz Server started on port 5004...");
        try (ServerSocket serverSocket = new ServerSocket(5004)) {
            while (true) {
                new QuizHandler(serverSocket.accept()).start();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}

class QuizHandler extends Thread {
    private Socket socket;
    // Requirement: Server stores MCQ questions [cite: 52]
    private String[][] quiz = {
        {"What is Java?", "A. Language", "B. Coffee", "A"},
        {"Is Socket TCP?", "A. Yes", "B. No", "A"}
    };

    public QuizHandler(Socket socket) { this.socket = socket; }

    public void run() {
        int score = 0;
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            for (String[] q : quiz) {
                out.println("QUESTION: " + q[0] + " | " + q[1] + " | " + q[2]); // Send question [cite: 53]
                String answer = in.readLine(); // Receive answer [cite: 55]
                if (answer != null && answer.equalsIgnoreCase(q[3])) {
                    score++;
                }
            }
            out.println("FINAL_SCORE: " + score + "/" + quiz.length); // Return score [cite: 56]
        } catch (IOException e) { System.out.println("Quiz interrupted."); }
    }
}