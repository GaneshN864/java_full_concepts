package trainee.thread;


class Bank{
	double balance=2000;
	public void widthraw(double amount) {
		synchronized (this) {
			if((balance-amount)>=0) {
				balance=balance-amount;
				System.out.println("Widthraw completed");
				System.out.println(Thread.currentThread().getName());
			}else {
				System.out.println("Not Enough money to widthraw");
			}
		}
		
		
	}
}

class ATM extends Thread{
	Bank bank=new Bank();
	public ATM(Bank b) {
		bank=b;
	}
	public void run() {
		bank.widthraw(2000);
	}
}


public class BankBalance {
	public static void main(String[] args) throws InterruptedException {
		
		Bank bank=new Bank();
		ATM atm =new ATM(bank);
		ATM atm2=new ATM(bank);
		atm.start();
		atm2.start();
		
		atm.join();
		atm2.join();
		
		System.out.println(bank.balance);
		
	}
	


}
