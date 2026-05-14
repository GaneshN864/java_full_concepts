package socket_programming;

import java.io.IOException;
import java.net.InetAddress;

public class GetIpAddress {
	public static void main(String[] args) throws IOException {
		InetAddress address=InetAddress.getByName("google.com");
		InetAddress address2=InetAddress.getByName("LocalHost");
		
		System.out.println("Host name: "+address.getHostName());
		System.out.println("IP address: "+address.getHostAddress());		
		System.out.println("IP address of local host: "+address2.getHostAddress());		
		
		boolean reachable=address.isReachable(1000);
		System.out.println("Is Google Reached: "+reachable);
	}
}
