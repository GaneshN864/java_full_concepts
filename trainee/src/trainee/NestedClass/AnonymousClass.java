package trainee.NestedClass;

public class AnonymousClass {
private String bankName="Global Bank";
	
	public void localService(String customerName,double amount) {
		
//		amount=2000;
		AnonymousNested anonymousnested= new AnonymousNested(){
			private double interestRate=8.5;
//			interestRate=20;
			public void loanProcess() {
				System.out.println("bank: "+bankName);
				System.out.println("customer name "+customerName);
				System.out.println("Interest Rate "+interestRate);
				double total=amount+(amount*interestRate/100);
				System.out.println("Total Payable :"+total);
//				System.out.println("0")
			}
			
		};
		anonymousnested.loanProcess();
		
	}
	
//	localService.loanProcess();



}
