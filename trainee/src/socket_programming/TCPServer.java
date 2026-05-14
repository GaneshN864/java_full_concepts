package socket_programming;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
	public static void main(String[] args) {
		int port = 8000;

		try (ServerSocket serverSocket = new ServerSocket(port)) {
			System.out.println("Server started waiting for client connection");

			Socket clientSocket = serverSocket.accept();

			System.out.println("Client connection : " + clientSocket.getInetAddress().getHostAddress());
			clientSocket.close();

		} catch (IOException e) {}
	}

}
