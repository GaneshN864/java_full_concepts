package trainee.dto;

public interface CardVerification {
	int numDigits=14;
	
	public boolean verification(String cardNumber);
	
	default String makeCardNumber(String cardNumber) {
		String cleanNum=cardNumber.replace("-", "");
		String last4=cleanNum.substring(cleanNum.length()-4);
		return "XXXX-XXXX-XXXX-"+last4;
	}
	
	static boolean isValidFormate(String cardNumber) {
		return false;
	}

}
