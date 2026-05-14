package trainee.day2.task;

public class WrapperClass {
	public static void main(String[] args) {
		Integer a=10,b=20;
		Double a1=2.0,b1=4.0;
		Byte a2=12,b2=24;
		
		//auto-unboxing
		int resultInteger=a+b;
		double resultDouble=a1+b1;
		byte resultByte =(byte) (a2 + b2);
		
		System.out.println(resultInteger);
		System.out.println(resultDouble);
		System.out.println(resultByte);
		
		
		int a3=30,b3=40;
		double a4=3.0,b4=4.0;
		byte a5=23,b5=30;
		
		
		//auto-boxing
		Integer resultInteger1=a3+b3;
		Double resultDouble1=a4+b4;
		Byte resultByte1=Byte.valueOf((byte)(a5 + b5));
		
		System.out.println(resultInteger1);
		System.out.println(resultDouble1);
		System.out.println(resultByte1);
		
		
		Integer k=1000;
		Integer k1=1000;
		//without 
		System.out.println(k==k1);
		System.out.println(k.equals(k1));
		
	// == for the wrappper class and the non primitive date it will check the memory address not a value
	// .equals() it will check the values is equal or not
		
	}

}
