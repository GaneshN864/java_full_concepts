package trainee.day3.task;

public class StringConcatination {
	public static void main(String[] args) {
		String s1="Java";
		String s2=null;
		
		
		System.out.println(s1+s2);
//		System.out.println(s1.concat(s2)); //concat cannot concat with null values;
		StringBuffer sb1= new StringBuffer(s1);
		StringBuffer sb2=new StringBuffer(s2);
		
//		System.out.println(sb1+sb2); // object cannot add with another object 
		
//		System.out.println(sb1.append(sb2));  //append cannot append null values;
		
	}

}
