package test.hospital;

public abstract class Doctor {
	private String nameString;
	public Doctor() {}
	
	public Doctor(String nameString) {
		this.nameString = nameString;
	}


	abstract void consult(Patient p);

}
