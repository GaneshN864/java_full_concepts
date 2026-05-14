package trainee.NestedClass;

public class LocalInnerClass {
	private String bankName="Global Bank";
	
	public void localService(String customerName,double amount) {
		class LocalProcess{
			private double interestRate=8.5;
			public void processLoan() {
				System.out.println("bank: "+bankName);
				System.out.println("customer name "+customerName);
				System.out.println("Interest Rate "+interestRate);
				double total=amount+(amount*interestRate/100);
				System.out.println("Total Payable :"+total);
			}
		}
		LocalProcess lic=new LocalProcess();
		lic.processLoan();
	}
	
	

}
