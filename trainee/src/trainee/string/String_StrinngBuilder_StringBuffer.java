package trainee.string;

public class String_StrinngBuilder_StringBuffer {
	
	public static void main(String[] args) {
		String s=" vicky";
		
		StringBuilder sb=new StringBuilder("good boy");
		sb.append(s);
		
		s=s+sb;
		System.out.println(s);
		System.out.println(sb);
		
		StringBuilder sb1=new StringBuilder("good");
		StringBuilder sb2=new StringBuilder("good");
		
		
		
		
	} 

}
