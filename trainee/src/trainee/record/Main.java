package trainee.record;

public class Main{

	public static void main(String[] args) {
		Account acc=new Account("1243","ganesh","08-06-2004");
		System.out.println(acc.accountHolderName());
		Account acc1=new Account("1234","ganesh","08-06-2004");
//		System.out.println(acc.accountHolderName());
		acc1.makePayment();
	}

}
