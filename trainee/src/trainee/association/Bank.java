package trainee.association;

public class Bank {
	private String BankName;
	private Address address;
	
	Bank(String BankName,String city){
		this.BankName=BankName;
		this.address=new Address(city);
	}

	public String getBankName() {
		return BankName;
	}


	public Address getAddress() {
		return address;
	}


	public void setBankName(String bankName) {
		BankName = bankName;
	}


	public void setAddress(Address address) {
		this.address = address;
	}
	
	public static void main(String[] args) {
		Bank bn=new Bank("icici", "chennai");
		Address a=bn.getAddress();
		bn=null;
//		Address a=bn.getAddress();
		System.out.println(a.getCity());
	}

}
