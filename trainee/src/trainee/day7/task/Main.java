package trainee.day7.task;

public class Main {
	public static void main(String[] args) {
////		PaymentProcessor payment=new PaymentProcessor();
//		WalletPayment wallet = new WalletPayment();
//		PaymentProcessor.payment(wallet);
//		PaymentProcessor.payment(new CreditCardPayment());
//		PaymentProcessor.payment(new UPIPayment());
//
//		// database
////		DataBaseConnection database=new DataBaseConnection();
////		DataBaseConnection.getConnection("JDBC://url","Ganesh", "ganesh123");
//
//		// Employee
////		new Employee(1,"Vicky",200000).new ReportGenerator().report();
//
////		Employee emp=new Employee(2,"Ganesh",20000);
////		emp.new ReportGenerator().report(emp);
//
//		new LoanValidation() {
//			@Override
//			public void validationLoan(short score) {
//				if (score > 900) {
//					System.out.println("Enter validb score");
//				} else if (score <= 900 && score >= 700) {
//					System.out.println("good Score");
//				} else if (score < 700 && score > 600) {
//					System.out.println("not bad Score");
//				} else
//					System.out.println("Dont Provide the loan");
//			}
//		}.validationLoan((short) 900);
//		
//		//Singleton 
//		Logger l = Logger.getLogger();
//		Logger l2 = Logger.getLogger();
//		System.out.println("Both are the same one:"+(l == l2));
//		
//		//Singleton DatabaseConnection
//		DataBaseConnection db=DataBaseConnection.connection();
//		DataBaseConnection db1=DataBaseConnection.connection();
//		
//		System.out.println("Both are the same one:"+(db.hashCode()==db1.hashCode()));
//		
//		//transport 
//		Transport t=FactoryTransport.getTransport("truck");
//		t.delivery();
//		Transport t1=FactoryTransport.getTransport("Ship");
//		t1.delivery();
//		
//		//singleton transport
//		FactoryTransport factory=FactoryTransport.getInstance();
//		factory.getTransport("ship").delivery();
// 		factory.getTransport("truck").delivery();
		
		WalletPayment wallet = new WalletPayment();
		DeliveryService dl=new DeliveryService();
		dl.delivery("Ship", wallet);
		
 	
	}

}
