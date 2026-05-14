package utility.random;

import java.security.SecureRandom;
import java.util.Random;

public class Randomnew {
	public static void main(String[] args) {
		Random random=new Random();
		int a=random.nextInt(100000,1000000);
		System.out.println(a);
		
		SecureRandom secureRandom=new SecureRandom();
		int b=random.nextInt(100000,1000000);
		System.out.println(b);
		
		
		String[] str1= {"Mohan","Kamal","Vicky"},str2= {"raj","kumar","Moorthy"};
		String name=str1[secureRandom.nextInt(str1.length)]+" "+str2[secureRandom.nextInt(str2.length)];
		System.out.println(name);
	
	}

}
