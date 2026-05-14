package trainee.product;

import java.util.ArrayList;
import java.util.List;

public class Category {
	private String name;
	List<Product> products;

	public Category(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void addProducts(Product product) {
		if (products == null) {
			products = new ArrayList<Product>();
		}
		products.add(product);
	}
	public void displayProduct() {
		if (products == null) {
			System.out.println("No Product Available in this catagory");
			return;
		}
		for (Product p : products) {
			System.out.println("\tProduct name: " + p.name());
			System.out.println("\tProduct Price: " + p.price());
			System.out.println();
		}
		System.out.println("===========================================");
	}

}
