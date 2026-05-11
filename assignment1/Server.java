import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Step 1: Create server socket on port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for client...");

            // Step 2: Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            // Step 3: Create input stream to receive message from client
            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            // Step 4: Create output stream to send message to client
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            // Step 5: Read message from client
            String message = input.readLine();
            System.out.println("Client says: " + message);

            // Step 6: Send reply to client
            output.println("Hello Client, message received!");

            // Step 7: Close socket connection
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}