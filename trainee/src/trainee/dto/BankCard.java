package trainee.dto;

public abstract class BankCard {
	protected String cardNumber;
	protected String cardHolderName;
	protected String bankName;
	
	public BankCard() {}
	
	public BankCard(String cardNumber, String cardHolderName, String bankName) {
		this.cardNumber = cardNumber;
		this.cardHolderName = cardHolderName;
		this.bankName = bankName;
	}
	public void showCardDetails() {
		System.out.println("Bank: "+bankName);
		System.out.println("Card Holder Name"+cardHolderName);
		System.out.println("Card Number "+cardNumber);
	}
	
	abstract public void makePayment(double amount);
	
	public static void display() {
		System.out.println("hi i am static");
	}

}
