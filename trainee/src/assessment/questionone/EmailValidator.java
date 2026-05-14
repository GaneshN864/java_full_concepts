package assessment.questionone;

public class EmailValidator implements Validator{
	
	@Override
	public void validation(String input) throws InvalidEmailException{
		if(!(input.contains("@") && input.contains(".com"))) {
			throw new InvalidEmailException("Invalid Email: "+input);
		}
	}

}
