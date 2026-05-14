package trainee;

public class TypeConvension {

	public static void main(String[] args) {
		Integer i=10;
		int a=20;
		String s="vicky";
		String s2="130";
		
		int num=Integer.parseInt(s2);
		int num2=(int)Long.parseLong(s2);
		
		
		Integer k=Integer.valueOf(s2);
		k++;
		System.out.println(k);
		
		
		String s3=Integer.toString(a);
		s3=s3+1;
		System.out.println(s3);
		
		
	}

}
