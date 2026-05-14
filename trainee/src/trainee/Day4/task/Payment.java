package trainee.Day4.task;

public class Payment {
	private int paymentId;
	private double amount;
	private String paymentMode;
	private String status;
	public Payment(int paymentId, double amount, String paymentMode, String status) {
		super();
		this.paymentId = paymentId;
		this.amount = amount;
		this.paymentMode = paymentMode;
		this.status = status;
	}
	public Payment(Payment p) {
		super();
		this.paymentId = p.paymentId;
		this.amount = p.amount;
		this.paymentMode = p.paymentMode;
		this.status = p.status;
	}
	
	@Override
	public String toString() {
		return "Payment [paymentId=" + paymentId + ", amount=" + amount + ", paymentMode=" + paymentMode + ", status="
				+ status + "]";
	}
	public static void main(String[] args) {
		Payment p1=new Payment(102,2000,"UPI","success");
		Payment p2=new Payment(p1);
		
		System.out.println(p1);
		System.out.println(p2);
		
		p1.status="fail";
		
		System.out.println(p1);
		System.out.println(p2);
	}
}
