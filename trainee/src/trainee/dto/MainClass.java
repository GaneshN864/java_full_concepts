package trainee.dto;

import java.util.ArrayList;
import java.util.List;

public class MainClass {
	public static void main(String[] args) {
		Account account1 = new Account(123, "vicky", 20000);
		Account account2 = new Account(account1);

//		account2.setBalance(10);
		System.out.println(account1);
		System.out.println(account2);

		Account account3 = new Account(143, "ganesh");
		System.out.println(account3);

//		Account account4=new Account();

		System.out.println(account1.equals(account2));

		System.out.println(account1.toString().equals(account2.toString())); // without using hash code and equals but
																				// not a good way to do it (it only work
																				// in class does not override the
																				// hashcode and equals method)

		System.out.println(account1.toString() == account2.toString());

		ProcessAccount p = new ProcessAccount();

		p.dispplayAccountInfo(account1);
		SavingAccount sa = new SavingAccount(12, "vicky", 20000, 1000);
		p.dispplayAccountInfo(sa);

//		SavingAccount sa1=(SavingAccount) new Account(123,"vicky",20002);  not possible
//		System.out.println(sa1.getAccountHolderName());
//		p.dispplayAccountInfo(sa1);

		List<Account> l = new ArrayList<>();
		l.add(new SavingAccount(12, "vasu", 20000, 1000));
		l.add(new CurrentAccount());
		l.add(new Account(13, "ganesh", 3000));

		for (Account a : l) {
			System.out.println(a);
		}

		Account account = new Account();
		SavingAccount sa3 = new SavingAccount();

		Account sa1 = sa3.getInfo();
		Account sa2 = account.getInfo();

		System.out.println(sa1.getClass());
		System.out.println(sa2.getClass());
		
		
		CardSecurity cardSecurity =new CardSecurity();
		
		cardSecurity.display();

	}
}
