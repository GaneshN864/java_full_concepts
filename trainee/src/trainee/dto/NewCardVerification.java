package trainee.dto;

public interface NewCardVerification {
//	default String makeCardNumber(String cardNumber) {
//		String cleanNum=cardNumber.replace("-", "");
//		String last4=cleanNum.substring(cleanNum.length()-4);
//		return "YYYY-YYYY-YYYY"+last4;
//	}
	static boolean isValidFormate(String cardNumber) {
		return true;
	}

}
