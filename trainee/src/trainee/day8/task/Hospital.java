package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Hospital {
	private String hospitalName;
	private List<Doctor> doctors;
	
	public Hospital(String hospitalName) {
		this.hospitalName=hospitalName;
	}
	
	public Hospital(String hospitalName,String doctorName) {
		this(hospitalName);
		addDoctor(doctorName);
	}
	public void addDoctor(Doctor doctor) {
		if(doctors==null) {
			doctors=new ArrayList<Doctor>();
		}
		doctors.add(doctor);
	}
	
	public void addDoctor(String doctorname) {
		if(doctors==null) {
			doctors=new ArrayList<Doctor>();
		}
		addDoctor(new Doctor(doctorname));
	}
	
	public void displayInfo() {
		System.out.println("Hospital Name:"+hospitalName);
		if(doctors==null) {
			System.out.println("No Doctor");
		}else {
			for(Doctor doctor:doctors) {
				doctor.displayInfo();
			}
		}
	}
}
