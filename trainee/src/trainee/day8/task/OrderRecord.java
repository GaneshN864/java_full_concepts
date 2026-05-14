package trainee.day8.task;

public record OrderRecord(String orderId,String productName,double amount) {
	
	public String toString() {
		return String.format(" order ID: %s \n product Name :%s \n amount :%.2f\n================",orderId,productName,amount);
		
	}

}
