package trainee.dto;

public final class SavingAccount extends Account {
	public SavingAccount() {}
	public SavingAccount(long accountNumber, String accountHolderName, double balance,double minBalance) {
		super(accountNumber, accountHolderName, balance);
		this.minBalance=minBalance;
		
	}

	private double minBalance;

	public double getMinBalance() {
		return minBalance;
	}

	public void setMinBalance(double minBalance) {
		this.minBalance = minBalance;
	}
	
	
	@Override
	public SavingAccount getInfo() {
		return this;
	}
	
}
