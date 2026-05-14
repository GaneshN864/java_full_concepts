package trainee.Day4.task;

public class OrderItem {
	private int itemId,quantity;
	private String productName;
	private float pricePerUnit;
	public OrderItem() {
	}
	public OrderItem(int itemId, int quantity, String productName, float pricePerUnit) {
		this.itemId = itemId;
		this.quantity = quantity;
		this.productName = productName;
		this.pricePerUnit = pricePerUnit;
	}
	public OrderItem(OrderItem o) {
		this.itemId = o.itemId;
		this.quantity = o.quantity;
		this.productName = o.productName;
		this.pricePerUnit = o.pricePerUnit;
	}
	
	public void calculateSubTotal() {
		System.out.println("Total: "+(quantity*pricePerUnit));
	}
	public void displayItemDetails() {
		System.out.println("Item Id: "+itemId);
		System.out.println("Quantity: "+quantity);
		System.out.println("ProductName: "+productName);
		System.out.println("Price Per Unit: "+pricePerUnit);
	}
	
	public static void main(String[] args) {
		OrderItem o1=new OrderItem();
		OrderItem o2=new OrderItem(12,10,"laptop",20000.00f);
		
		o1.displayItemDetails();
		o2.displayItemDetails();
	}
}
