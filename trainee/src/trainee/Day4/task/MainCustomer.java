package trainee.Day4.task;

public class MainCustomer {
	public static void display(Customer c) {
		System.out.println("Customer id: "+c.getCustomerId());
		System.out.println("Name: "+c.getName());
		System.out.println("Email: "+c.getEmail());
		System.out.println("PhoneNumber: "+c.getPhoneNumber());
	}
	public static void main(String[] args) {
		Customer c1=new Customer(11,"vicky","vicky69@gmail.com");
		Customer c2=new Customer(12,"vicky1","vicky69@gmail.com");
		
		display(c1);
		display(c2);
		
		
	}

}
