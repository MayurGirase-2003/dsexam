import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Step 1: Connect to server using localhost and port 5000
            Socket socket = new Socket("localhost", 5000);

            // Step 2: Create output stream to send message to server
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            // Step 3: Create input stream to receive message from server
            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            // Step 4: Send message to server
            output.println("Hello Server!");

            // Step 5: Read response from server
            String response = input.readLine();
            System.out.println("Server says: " + response);

            // Step 6: Close socket
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}