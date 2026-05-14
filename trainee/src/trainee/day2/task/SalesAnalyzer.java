package trainee.day2.task;

public class SalesAnalyzer {
	public static void main(String[] args) {
		
		
		//part1 : Declaring and Using Variable
		String productName = "Mobile";
		short quantitySold = 12;
		float pricePerItem = 13000.23f;
		float totalSales = quantitySold*pricePerItem;
		
		System.out.println("Product Details");
		System.out.println("Product name: "+productName);
		System.out.println("Quantity sold: "+quantitySold);
		System.out.println("Price per Item: "+pricePerItem);
		System.out.println("Total Sales: "+totalSales);
		
		
		//part 2: Type Casting:
		int totalSalesInt=(int) totalSales;
		System.out.printf("The impact is:%.2f ",Math.abs(totalSalesInt-totalSales));
		System.out.println("is this narrowing");
		
		double quantitySoldDouble =quantitySold;
		System.out.println("Doubled Quantity is: "+quantitySoldDouble);
		System.out.println("widening");
	}

}
