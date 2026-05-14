package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Order {
	private List<OrderItem>orderItems=new ArrayList<OrderItem>();
	
	public Order() {}
	public Order(String itemName,int quantity,double price) {
		addOrderItem(itemName,quantity,price);
	}
	
	public void addOrderItem(String itemName,int quantity,double price) {
		orderItems.add(new OrderItem(itemName,quantity,price));
	}
	public void calculateTotal() {
		if(orderItems==null) {
			System.out.println("Order Item not found");
		}else {
			double totalAmount=0;
			for (OrderItem orderItem : orderItems) {
				totalAmount+=(orderItem.price()*orderItem.quantity());
			}
			System.out.println("Total Amount: "+totalAmount);
		}
	}
	
	public void displayOrderSummary() {
		if(orderItems==null) 
			System.out.println("Order Item not found");
		else {
			for (OrderItem orderItem : orderItems) {
				System.out.println(orderItem);
			}
			calculateTotal();
		}
	}

}
