package socket_programming.server_and_client_UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
	public static void main(String[] args) {
		int port=5000;
		
		try(DatagramSocket socket=new DatagramSocket(port)){
			System.out.println("UDP server");
			byte[] byteArray=new byte[1024];
			DatagramPacket packet=new DatagramPacket(byteArray,byteArray.length);
			
			socket.receive(packet);
			String message=new String(packet.getData());
			System.out.println(message);
		}catch (Exception e) {
			// TODO: handle exception
		}
	}

}
