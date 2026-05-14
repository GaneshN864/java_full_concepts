package trainee.product;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
	List<Category> category = new ArrayList<Category>();

	public Catalog() {
		category.add(new Category("Dairy"));
		category.add(new Category("Oil"));
	}

	public void display() {
		for(Category c :  category) {
			System.out.println("Category Name: "+c.getName());
			c.displayProduct();
		}
	}
}
