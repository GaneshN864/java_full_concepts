package trainee.exercise11;

import java.io.Serializable;
import java.util.ArrayList;

public class Product implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2855356464185854433L;
	
	
	
	private int productId;
	private String productName;
	private double price;

	public Product(int productId, String productName, double price) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", price=" + price + "]";
	}
	
	
	
}
