package trainee.dto;

public class CardMain {
	public static void main(String[] args) {
		CreditCard creditCard=new CreditCard("123524-123456123", "ganesh", "indian", 100000);
		BankCard debitCard=new DebitCard("123524-123456123", "Vicky", "icici", 10000);
		
		creditCard.showCardDetails();
		creditCard.makePayment(100000000);
		
		
		
		debitCard.showCardDetails();
		debitCard.makePayment(200);
		
		DebitCard debitCard1=(DebitCard) debitCard;
		System.out.println(debitCard1.verification("423524-12345612"));
		
		System.out.println(debitCard1.makeCardNumber("423524-12345612"));
		
		
		
	}

}
