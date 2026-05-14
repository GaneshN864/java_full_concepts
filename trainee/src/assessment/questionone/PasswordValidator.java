package assessment.questionone;

public class PasswordValidator implements Validator{

	@Override
	public void validation(String input) throws WeakPasswordException {
		if(input.length()<8) {
			throw new WeakPasswordException("Weak Password : " +input);
		}
	}

}
