package trainee.factorypattern;

public class CardFactory {
	
	public static BankCard getCard(String card) {
		if(card.equalsIgnoreCase("credit")) {
			return new CreditCard();
		}else if(card.equalsIgnoreCase("debit")) {
			return new DebitCard();
		}
		return null;
	}

}
