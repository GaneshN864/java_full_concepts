package trainee.exception.custom;

public class userAge {
	public static void setAge(int age){
		if(age<0 ||age>120) {
			throw new InvalidAge("you are Wrong!!! Enter the correct age between 1 to 120");
		}
	}
	public static void main(String[] args) {
		try {
			setAge(-1);
		}catch(InvalidAge e) {
			System.err.println(e.getMessage());
		}
		
	}
}
