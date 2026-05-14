package trainee.dto;
public class CreditCard extends BankCard {
	private double creditLimit;
	private double amountUsed;
	
	public CreditCard(String cardNumber, String cardHolderName, String bankName,double creditLimit) {
		super(cardNumber,cardHolderName,bankName);
		this.creditLimit=creditLimit;
		this.amountUsed=0;
	}
	@Override
	public void makePayment(double amount) {
		if(amountUsed+amount<=creditLimit) {
			amountUsed+=amount;
			System.out.println("Credit card payment success");
		}
		else {
			System.out.println("Credit card limit Exits");
		}
	}
	
}
