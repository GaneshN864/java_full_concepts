package socket_programming;

import java.net.Socket;

public class TCPClient {
	public static void main(String[] args) {
		String serverAddess = "localhost";
		int port = 8000;
		try (Socket socket = new Socket(serverAddess, port)) {
			System.out.println("Connection to server: " + socket.getInetAddress().getHostAddress());
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("client error: " + e.getMessage());
		}
	}
}
