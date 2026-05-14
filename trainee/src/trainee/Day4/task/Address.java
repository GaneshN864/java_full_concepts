package trainee.Day4.task;

public class Address {
	private String street,city;
	private int pincode;
	public Address(String street, String city, int pincode) {
		this.street = street;
		this.city = city;
		this.pincode = pincode;
	}
	public Address(Address a) {
		this.street = a.street;
		this.city = a.city;
		this.pincode = a.pincode;
	}
	
	
	@Override
	public String toString() {
		return "Address [street=" + street + ", city=" + city + ", pincode=" + pincode + "]";
	}
	public static void main(String[] args) {
		Address a1=new Address("kovil Street ","Chennai",604404);
		Address s2=new Address(a1);
		System.out.println(a1);
		System.out.println(s2);
		
		s2.city="Madurai";
		System.out.println(a1);
		System.out.println(s2);
		
		
	}

}
