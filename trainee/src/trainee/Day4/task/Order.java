package trainee.Day4.task;

public class Order {
	private int orderId;
	private String customerName;
	private double totalAmount;
	private String shoppingAddress;
	public Order() {
	}
	public Order(int orderId, String customerName) {
		this(orderId,customerName,0.0,null);
	}
	public Order(int orderId, String customerName, double totalAmount, String shoppingAddress) {
		this.orderId = orderId;
		this.customerName = customerName;
		this.totalAmount = totalAmount;
		this.shoppingAddress = shoppingAddress;
	}
	
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", customerName=" + customerName + ", totalAmount=" + totalAmount
				+ ", shoppingAddress=" + shoppingAddress + "]";
	}
	public static void main(String[] args) {
		
		Order o1=new Order();
		Order o2=new Order(10,"vicky");
		System.out.println(o1);
		System.out.println(o2);
		
	}
}
