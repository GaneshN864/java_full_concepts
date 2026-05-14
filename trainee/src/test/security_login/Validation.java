package test.security_login;

public class Validation {
	public static void validate(String name,String password)throws InvalidUsernameException {
		if(name==null||"".equalsIgnoreCase(name)||" ".contentEquals(name)) {
			throw new InvalidUsernameException("Enter the Correct username try Again");
		} 
		if(password.length()<8) {
			throw new WeakPasswordException("Password Should be atleast 8 Characters");
		}
		char []newpassword=password.toCharArray();
		int flag=0;
		for(char a:newpassword ) {
			if(Character.isDigit(a)) {
				flag++;
			}
		}
		if(flag==0) {
			throw new WeakPasswordException("Password must contain atleast one digit");
		}
		System.out.println("You are Sucessfully Logined");
	} 
}
