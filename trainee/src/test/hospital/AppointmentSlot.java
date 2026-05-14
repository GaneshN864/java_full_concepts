package test.hospital;

public class AppointmentSlot {
	static GeneralPhysician gp=new GeneralPhysician("Moorthy");
	static Surgeon surgeon=new Surgeon("Sathish");
	Patient patient;
	public AppointmentSlot(byte level) {		
		patient=new Patient(level);
		addPatient(patient,level);
	}
	
	public static void addPatient(Patient patient,byte level) {
		if(level<=5 && level>=1) {
			gp.consult(patient);
			System.out.println("General Physician");
		}else if(level>5 && level<=10) {
			surgeon.consult(patient);
			System.out.println("Surgeon");
		}else {
			System.out.println("Check the SeverityLevel");
		}
	}
	
	
}
