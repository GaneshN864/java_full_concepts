package trainee;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("https://courdinative-chestnutty-meda.ngrok-free.dev", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        out.println("Hello from client!");
        
        String reply = in.readLine();
        System.out.println("Server replied: " + reply);

        socket.close();
    }
}
