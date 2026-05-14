package utility.random;

import java.security.SecureRandom;
import java.util.Random;

public class Random_Conflict {
	public static void main(String[] args) {
		Random random=new Random(-2);
		Random random1=new Random(-2);
		
		System.out.println(random.nextInt());
		System.out.println(random1.nextInt());
		
		SecureRandom srandom=new SecureRandom();
		SecureRandom srandom1=new SecureRandom();
		
		System.out.println(srandom.nextInt());
		System.out.println(srandom1.nextInt());
	}
}
