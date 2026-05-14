package trainee.exercise11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class SmallStore {
	static ArrayList<Product> products=new ArrayList<Product>();
	public static void main(String[] args) {
		
//		Product p1=new Product(1, "Milk", 40) ;
//		Product p2=new Product(2, "Biscuts", 20);
//		Product p3=new Product(3,"Chips", 5);
//		Product p4=new Product(4, "flore", 120);
//		Product p5=new Product(5, "oil", 140);
//		
//		products.add(p1);
//		products.add(p2);
//		products.add(p3);
//		products.add(p4);
//		products.add(p5);
//		
//		try(ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("src/data/productList.txt"))) {
//			objectOutputStream.writeObject(products);
//		} catch (Exception e) {
//			System.out.println("Exception Occur in Writing");
//		}
		
		try (ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("src/data/productList.txt"))){
			ArrayList<Product> products=(ArrayList<Product>)objectInputStream.readObject();
			for(Product p:products) {
				System.out.println(p);
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception Occur in Reading");
		}
				
	}

}
