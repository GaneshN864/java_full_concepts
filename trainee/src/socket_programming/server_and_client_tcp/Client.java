package socket_programming.server_and_client_tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
	public static void main(String[] args) throws UnknownHostException, IOException, InterruptedException {
		Socket socket=new Socket("localhost",5000);
		BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter printWriter=new PrintWriter(socket.getOutputStream(),true);
		
		
		Thread thread1=new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					String msg;
					System.out.println("Hello");
					while ((msg = bufferedReader.readLine()) != null) {
						System.out.println(msg);
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		});
		thread1.start();
		
		Thread writeThread = new Thread(new Runnable() {
			@Override
			public void run() {
				Scanner sc = new Scanner(System.in);
				while (true) {
					String message = sc.nextLine();
					printWriter.println(message);
				}
			}
		});
		writeThread.start();
		
	}

}
