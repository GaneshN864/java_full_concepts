package socket_programming.server_and_client_UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
	public static void main(String[] args) {
		String message="Hello UDP server";
		int port=5000;
		try (DatagramSocket socket=new DatagramSocket()){
			
			byte[] data=message.getBytes();
			
			InetAddress address=InetAddress.getByName("localhost");//127.0.0.1
			
			DatagramPacket pocket=new DatagramPacket(data, data.length,address,port);
			
			socket.send(pocket);
			
			System.out.println("Message send to server");
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
