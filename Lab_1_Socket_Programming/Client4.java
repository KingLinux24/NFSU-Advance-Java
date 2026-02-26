import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full path of file to upload: ");
        String filePath = sc.nextLine();
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("File not found!");
            return;
        }

        try (Socket socket = new Socket("localhost", 5003);
             DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            // Send metadata 
            dos.writeUTF(file.getName());
            dos.writeLong(file.length());

            // Send file content [cite: 44]
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int read;
                while ((read = fis.read(buffer)) != -1) {
                    dos.write(buffer, 0, read);
                }
            }
            System.out.println("Server Response: " + in.readLine());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}