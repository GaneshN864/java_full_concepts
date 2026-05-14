package trainee.day2.task;

public class LocalVariableTypeInference {

	public static void main(String[] args) {
//		 TODO Auto-generated method stub
		var discount =5.5;
		var total_items=100;
		System.out.println(((Object)discount).getClass().getSimpleName());
		System.out.println(((Object)total_items).getClass().getSimpleName());
		
		discount=200;// up-casting 
		System.out.println(discount);
		
//		discount ="vicky";  //the java will convert var with the value datatype, so that the discount is double so we cannot store the string.


	}

}
