package trainee.accessmodifier;

public class StaticVariable {
	int count;
	static int totalCount;
	
	StaticVariable(){
		count++;
		totalCount++;
	}
	

	public static void main(String[] args) {
		
		StaticVariable s1=new StaticVariable();
		StaticVariable s2=new StaticVariable();
		StaticVariable s3=new StaticVariable();
		
		System.out.println(s1.count);
		System.out.println(s2.count);
		System.out.println(s3.count);
		
		
		System.out.println();
		System.out.println(s1.totalCount);
		System.out.println(s2.totalCount);
		System.out.println(s3.totalCount);
	
	}
static {
	
}
}
