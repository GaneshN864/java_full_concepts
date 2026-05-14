package trainee.dto;

public class DebitCard extends BankCard implements CardVerification,NewCardVerification{
	private double accountBalance;

	public DebitCard(String cardNumber, String cardHolderName, String bankName, double accountBalance) {
		super(cardNumber, cardHolderName, bankName);
		this.accountBalance = accountBalance;
	}

	@Override
	public void makePayment(double amount) {
		if (amount > 0 && amount <= accountBalance) {
			System.out.println("Debited");
			accountBalance -= amount;
		} else {
			System.out.println("Insuffient Balance");
		}
	}

	public boolean verification(String cardNumber) {
		System.out.println("Verifying Debit ");
		if(cardNumber.replace("-","").length()!= numDigits) {
			System.out.println("Invalid Card Number");
			return false;
		}
		return cardNumber.startsWith("4");
		
	}
//	@Override
//	public String makeCardNumber(String cardNumber) {
//		String cleanNum=cardNumber.replace("-", "");
//		String last4=cleanNum.substring(cleanNum.length()-1);
//		return "XXXX-XXXX-XXXX-"+last4;
//	}

	
	
}
