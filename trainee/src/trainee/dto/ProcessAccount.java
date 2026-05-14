package trainee.dto;

public class ProcessAccount {

	
	public void dispplayAccountInfo(Account acnt) {
		System.out.println("========================================");
		System.out.println("Account Number"+acnt.getAccountNumber());
		System.out.println("Account Holder Name" +acnt.getAccountHolderName());
		System.out.println("Account Balance"+acnt.getBalance());
		if(acnt instanceof SavingAccount) {
			SavingAccount sa=(SavingAccount) acnt;
			System.out.println("Account Min balance"+sa.getMinBalance());
		}
	}
	
	public void withraw(Account acnt,double amount) {
		if(amount>0&& acnt.getBalance()>amount) {
			acnt.setBalance(acnt.getBalance()-amount);
			System.out.println("Balance After withraw is:"+acnt.getBalance());
			
		}
	}
	public void deposite(Account acnt,double amount) {
		if(amount>0) {
			acnt.setBalance(amount+acnt.getBalance());
			System.out.println("Deposite "+amount+ "now the balance is: "+acnt.getBalance());
		}
		else {
			System.out.println("enter the pasitive value");
		}
	}

}
