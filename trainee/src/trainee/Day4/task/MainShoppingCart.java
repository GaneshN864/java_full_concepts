package trainee.Day4.task;

public class MainShoppingCart {
	public static void main(String[] args) {
		ShoppingCart sc1=new ShoppingCart();
		ShoppingCart sc2=new ShoppingCart(1,"laptop",10,100000.00);
		double a=sc1.totalCast();
		System.out.println(a);
		double b=sc2.totalCast();
		System.out.println(b);
		
		
	}

}
