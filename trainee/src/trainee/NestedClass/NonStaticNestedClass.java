package trainee.NestedClass;

public class NonStaticNestedClass {
	private static String bankName="Indian";
	private String tagLine="make you bank simple";
	
	public static void method1() {
		System.out.println("Static method");
	}
	public void method2() {
		System.out.println("Non-static method");
	}
	
	
	// non-static Inner Class
	public class Branch{
		private String branchName;
		private String branchAddress;
		
		public Branch(String branchName, String branchAddress) {
			this.branchName = branchName;
			this.branchAddress = branchAddress;
		}
		 public void displayDetails() {
			 System.out.println("Bank Name "+bankName);
			 System.out.println("Branch name"+branchName);
			 System.out.println("branch Address "+branchAddress);
		 }
		
	}

	

}
