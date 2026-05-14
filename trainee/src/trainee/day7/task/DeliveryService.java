package trainee.day7.task;

public class DeliveryService {
	
	DeliveryTracker track=new DeliveryTracker();
	
	public void delivery(String transport,PaymentMode payment) {
//		payment.makePayment();
		Transport factory=FactoryTransport.getTransport(transport);
//		factory.delivery();
		System.out.print("Payment Method :");
		PaymentProcessor.payment(payment);
		track.TrackDelivery(factory);
	}
	
	class DeliveryTracker{
		public void TrackDelivery(Transport transport) {
//			
			System.out.print("Transport Mode :");
			transport.delivery();
		}
		
	}

}
