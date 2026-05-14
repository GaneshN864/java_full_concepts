package trainee.day8.task;

public class Books {
	private String bookName;
	private double price;
	public Books() {}
	
	public Books(String bookName,double price) {
		this.bookName=bookName;
		this.price=price;
	}

	public String getBookName() {
		return bookName;
	}

	public double getPrice() {
		return price;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return String.format("Book Name: %s\tPrice :%.2f", bookName,price);
	}
	
}
