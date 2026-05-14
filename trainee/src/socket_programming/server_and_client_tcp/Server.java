package socket_programming.server_and_client_tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
	public static void main(String[] args) {
		int port = 5000;
		try (ServerSocket ss = new ServerSocket(port)) {
			System.out.println(" server started waiting for client ....");
			Socket s = ss.accept();
	
			BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
			
			PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
			
			Thread serverThread = new Thread(new Runnable() {
				public void run() {
					try {
						String msg;
						while ((msg = br.readLine()) != null) {
							System.out.println(msg);
						}
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			});
			serverThread.start();
			
			Thread writeThread = new Thread(new Runnable() {
				@Override
				public void run() {
					Scanner sc = new Scanner(System.in);
					while (true) {
						String message = sc.nextLine();
						pw.println(message);
					}
				}
			});
			writeThread.start();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
