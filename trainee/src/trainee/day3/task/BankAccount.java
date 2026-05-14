package trainee.day3.task;

public class BankAccount {
	static String bankName="Indian Bank";
	final String ACCOUNT_TYPE="Saving";
	public static void main(String[] args) {
		BankAccount ba=new BankAccount();
		BankAccount ba1=new BankAccount();
		System.out.println(ba.bankName);
		System.out.println(ba.ACCOUNT_TYPE);
		System.out.println(ba1.bankName);
		System.out.println(ba1.ACCOUNT_TYPE);
		
	}

}
