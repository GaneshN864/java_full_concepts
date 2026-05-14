package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
	private String doctorname;
	private List<Patient> patients;
	
	public Doctor(String doctorname) {
		this.doctorname=doctorname;
	} 
	
	public Doctor(String doctorname,String patientName,int age) {
		this(doctorname);
		addPatients(patientName,age);
	}
	
	public void addPatients(Patient patient) {
		if(patients==null) {
			patients=new ArrayList<Patient>();
		}
		patients.add((patient));
	}
	
	public void addPatients(String patientName,int age) {
		if(patients==null) {
			patients=new ArrayList<Patient>();
		}
		addPatients(new Patient(patientName,age));
	}
	public void displayInfo() {
		System.out.println("Doctor Name:"+doctorname);
		if(patients==null) {
			System.out.println("No patients");
		}else {
			for(Patient patient:patients) {
				patient.displayInfo();
			}
		}
	}
	
}
