package trainee.Day4.task;

public class Seller {
	private int sellerId;
	private String name;
	private String email;
	private float rating;
	
	public Seller() {
	}
	
	public Seller(int sellerId, String name) {
		this(sellerId, name,null,0.0f);
	}
	
	
	private Seller(int sellerId, String name, String email, float rating) {
		this.sellerId = sellerId;
		this.name = name;
		this.email = email;
		this.rating = rating;
	}
	
	public int getSellerId() {
		return sellerId;
	}
	public void setSellerId(int sellerId) {
		this.sellerId = sellerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public float getRating() {
		return rating;
	}
	public void setRating(float rating) {
		if(rating>=0 || rating<=6) {
			System.out.println("Enter correct rating");
			return;
		}
		this.rating = rating;
	}
	
	
	@Override
	public String toString() {
		return "Seller [sellerId=" + sellerId + ", name=" + name + ", email=" + email + ", rating=" + rating + "]";
	}

	public static void main(String[] args) {
		Seller sc=new Seller(1,"vicky");
		System.out.println(sc);
		sc.setEmail("vicky@1234");
		System.out.println(sc);
		sc.setRating(-1f);
		System.out.println(sc);
		
	}
	

}
