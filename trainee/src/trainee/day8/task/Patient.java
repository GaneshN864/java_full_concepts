package trainee.day8.task;

public class Patient {
	private String patientName;
	private int age;
	public Patient(String patientName,int age) {
		this.patientName=patientName;
		this.age=age;
	}
	public String getPatientName() {
		return patientName;
	}
	public int getAge() {
		return age;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void displayInfo() {
		System.out.println("Patient name:"+patientName);
		System.out.println("Patient Age:"+age);
	}
	
}
