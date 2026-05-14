package trainee.Day4.task;

public class ShoppingCart {
	private int cartId;
	private String productName;
	private int quntity;
	private double unitPrice;
	
	public ShoppingCart() {}

	public ShoppingCart(int cartId, String productName, int quntity, double unitPrice) {
		
		this.cartId = cartId;
		this.productName = productName;
		this.quntity = quntity;
		this.unitPrice = unitPrice;
	}
	public double totalCast() {
		
		return quntity*unitPrice;
	}
	

}
