package test.product;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
	List<Category> category;

	public Catalog(ArrayList<Category> categories) {
		this.category = categories;
	}

	public Catalog(Category c) {
		addCategory(c);
	}

	public void addCategory(Category c) {
		if (category == null) {
			category = new ArrayList<Category>();
		}
		category.add(c);
	}

	public void displayDetails() {
		for (Category c : category) {
			System.out.println("Category: " + c.getName());
			System.out.println();
			c.displayProduct();
		}
	}
}
