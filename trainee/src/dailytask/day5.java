package dailytask;
//@FunctionalInterface
//interface create{
//	public void sum();
//}

public class day5 {
	public static void main(String[] args) {
		int[] a= {1,0};
		
		int b=(a.length*(a.length+1)/2),count=0;
		for (int i : a) {
			count+=i;
		}
		System.out.println(b-count);
		
//		create c=()->{
//			System.out.print("a");
//		};
//		c.sum();
	}
	
}
