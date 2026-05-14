package trainee.conditionalstatment;

public class SwitchReturnValue {
	public static void main(String[] args) {
		
		
		int discount=switch(10) {
		case 10: yield 0;
		default: yield 2; //default is mandatory 
		}; //end of the switch ';' is mandatory 
		
		System.out.println(discount);
	}

}
