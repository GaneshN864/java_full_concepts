package trainee.dto;

//import java.lang.annotation.Annotation;
@SecureCard
public class CardSecurity{
		void display() {
			System.out.println("hello");
			if(this.getClass().isAnnotationPresent(SecureCard.class)) {
				System.out.println("Secure card verified");
			}else {
				System.out.println("Unsecure card");
			}
		}

	

		
}
