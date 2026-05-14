package test.hospital;

import java.util.ArrayList;
import java.util.List;

public class GeneralPhysician extends Doctor {
	
	public GeneralPhysician() {
		
	}
	public GeneralPhysician(String name) {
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
