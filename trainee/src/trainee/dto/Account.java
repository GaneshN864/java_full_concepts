package trainee.dto;

import java.util.Objects;

public sealed class Account permits SavingAccount,CurrentAccount  {
	
	private long accountNumber;
	private String accountHolderName;
	private double balance;
	 public Account() {}
	
	public Account(long accountNumber, String accountHolderName, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public Account(Account a) {
		this.accountNumber = a.accountNumber;
		this.accountHolderName = a.accountHolderName;
		this.balance =a.balance;
	}

	public Account(long a) {
		this(a,null,0.0);
	}
	
	public Account(long accountNumber,String accountHolderName) {
		this(accountNumber,accountHolderName,0.0);
	}
	
	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
		
	}
	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", accountHolderName=" + accountHolderName + ", balance="
				+ balance + "]";
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(accountHolderName, accountNumber, balance);
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Account other = (Account) obj;
		return Objects.equals(accountHolderName, other.accountHolderName) && accountNumber == other.accountNumber
				&& Double.doubleToLongBits(balance) == Double.doubleToLongBits(other.balance);
	}
	
	
	
//	public static void main(String[] args) {
//		Account account1=new Account(1);
//		System.out.println(account1);
//	}
	
	public void dispplayAccountInfo(Account acnt) {
		System.out.println("========================================");
		System.out.println("I am Account class");
		System.out.println("Account Number"+accountNumber);
		System.out.println("Account Holder Name" +accountHolderName);
		System.out.println("Account Balance"+balance);
		if(this instanceof SavingAccount) {
			SavingAccount sa=(SavingAccount) this;
			System.out.println("Account Min balance"+sa.getMinBalance());
		}
	}
	
	public Account getInfo() {
		return this;
	}
}
