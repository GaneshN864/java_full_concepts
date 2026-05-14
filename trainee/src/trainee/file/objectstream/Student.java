package trainee.file.objectstream;

import java.io.Serializable;

public class Student implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2347087922385551837L;
	
	static String schoolName="ABC School";
	transient String password;
	
	int rollNumber;
	String name;
	double marks;
	
	public Student(String password, int rollNumber, String name, double marks) {
		this.password = password;
		this.rollNumber = rollNumber;
		this.name = name;
		this.marks = marks;
	}
	
	@Override
	public String toString() {
		return "Student [schoolName=" + schoolName + ", password=" + password + ", rollNumber=" + rollNumber + ", name="
				+ name + ", marks=" + marks + "]";
	}
	
	

}
