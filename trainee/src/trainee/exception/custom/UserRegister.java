package trainee.exception.custom;

public class UserRegister {
	public static void register(String name, String email) throws InvalidEmailException{
		if (email == null || email.isBlank() || !email.contains("@")) {
//			try {
			throw new InvalidEmailException("Enter the Correct email id it should not like this:" + email
					+ " Email must contain @ and it not shouble be null");
//		}catch (Exception e) {
//			System.err.println(e.getMessage());
//		}
		}
	}

	public static void main(String[] args) {
		try {
			register("ganesh","ganesh");
			System.out.println("Successfully registered");
		}catch (InvalidEmailException e) {
				System.err.println(e.getMessage());
		}

//		register("ganesh", "ganesh");
	}
}
