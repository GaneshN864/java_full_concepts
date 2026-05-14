package trainee.Day4.task;

public class Coupon {
	private long couponCode;
	private byte discountPercent;
	private static String platFormName="ShopEasy";
	
	public Coupon(long CC) {
		couponCode=CC;
		discountPercent=5;
	}

	public Coupon(long couponCode, byte discountPercent) {
		this.couponCode = couponCode;
		this.discountPercent = discountPercent;
	}

	@Override
	public String toString() {
		return "Coupon [couponCode=" + couponCode + ", discountPercent=" + discountPercent + " 4platFormName"+platFormName +"]";
	}
	public static void main(String[] args) {
		Coupon c1=new Coupon(11234567l);
		System.out.println(c1);
		Coupon c2=new Coupon(12345l,(byte)20);
		System.out.println(c2);
		
	}
	
}
