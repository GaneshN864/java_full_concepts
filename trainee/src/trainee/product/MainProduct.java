package trainee.product;

public class MainProduct {
	public static void main(String[] args) {
		Product p1 = new Product("Milk", 40);
		Product p2 = new Product("Butter", 50);
		
		Product p3 = new Product("Sunflower Oil", 120);
		Product p4 = new Product("Groundnut Oil", 40);
		
		Catalog catalog=new Catalog();
		
		catalog.category.get(0).addProducts(p1);
		catalog.category.get(0).addProducts(p2);
		
		catalog.category.get(1).addProducts(p3);
		catalog.category.get(1).addProducts(p4);
		
		catalog.display();
	}
}


