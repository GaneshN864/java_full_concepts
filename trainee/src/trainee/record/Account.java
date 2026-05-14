package trainee.record;

import trainee.day7.task.PaymentMode;

public record Account(String accountNumber,String accountHolderName,String DOB) implements PaymentMode{
	//it is the record constructor
	
	public Account{
		if(accountNumber == null || accountNumber.isBlank()) {
//			throw new IllegalArgumentException("Account number cannot be null or balnk");
			accountNumber="ganesh";
		}else if(accountHolderName == null || accountHolderName.isBlank()) {
			throw new IllegalArgumentException("Account Holdername cannot be null or balnk");
		}else if(DOB==null || DOB.isBlank()) {
			throw new IllegalArgumentException("Account DOB cannot be null or balnk");
		}
	}
	
	// is for the validation once the validation is done then the object will create 

	@Override
	public void makePayment() {
		System.out.println(accountNumber);
		
	}
}
