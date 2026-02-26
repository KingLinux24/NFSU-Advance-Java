import java.io.*;
import java.net.*;

public class Server4 {
    public static void main(String[] args) {
        System.out.println("File Server started on port 5003...");
        try (ServerSocket serverSocket = new ServerSocket(5003)) {
            while (true) {
                new FileHandler(serverSocket.accept()).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class FileHandler extends Thread {
    private Socket socket;
    public FileHandler(Socket socket) { this.socket = socket; }

    public void run() {
        try (DataInputStream dis = new DataInputStream(socket.getInputStream());
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            // Read metadata 
            String fileName = dis.readUTF();
            long fileSize = dis.readLong();
            
            // Create file and stream to write bytes [cite: 43]
            File file = new File("uploaded_" + fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                byte[] buffer = new byte[4096];
                int read = 0;
                long totalRead = 0;
                while (totalRead < fileSize && (read = dis.read(buffer)) != -1) {
                    fos.write(buffer, 0, read);
                    totalRead += read;
                }
            }
            System.out.println("File " + fileName + " received successfully.");
            out.println("Upload Success: Received " + fileName); // Extension [cite: 50]
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}