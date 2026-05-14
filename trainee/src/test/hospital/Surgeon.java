package test.hospital;

import java.util.ArrayList;
import java.util.List;

public class Surgeon extends Doctor{
	
	public Surgeon() {}
	
	public Surgeon(String name) {
		super(name);
	}
	List<Patient> patients;
	@Override
	void consult(Patient p) {
		if(patients==null) {
			patients=new ArrayList<Patient>();
		}
		patients.add(p);
		
	}

}
