package trainee.factorypattern;

public class CardissuingSystem {
	public void applyCard(String cardType) {
		System.out.println("Customer requested for "+cardType+"card");
		BankCard card=CardFactory.getCard(cardType);
		if(card== null) {
			System.out.println("Sorry, this card not avalabile");
		}else {
			card.issueCard();
		}
	}

}
