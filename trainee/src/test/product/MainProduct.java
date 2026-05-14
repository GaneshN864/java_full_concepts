package test.product;

import java.util.ArrayList;

public class MainProduct {
	public static void main(String[] args) {
		Product p1 = new Product("Milk", 40);
		Product p2 = new Product("Butter", 50);
		Category category1 = new Category("Dairy Products");
		category1.addProduct(p1);
		category1.addProduct(p2);

		Product p3 = new Product("Sunflower Oil", 120);
		Product p4 = new Product("Groundnut Oil", 40);

		Category category2 = new Category("Cooking Oil Products");
		category2.addProduct(p3);
		category2.addProduct(p4);

		ArrayList<Category> categories = new ArrayList<Category>();
		categories.add(category1);
		categories.add(category2);

		Catalog catalog = new Catalog(categories);
		catalog.displayDetails();

	}
}
