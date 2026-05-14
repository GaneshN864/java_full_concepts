package trainee.file.objectstream;

import java.io.Serializable;

public class Employee implements Serializable{
	
	/**
	 * 
	 **/
	private static final long serialVersionUID = -4211695131791937179L;
	
	int id;
	String name;
	String address;
	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + " Address="+ address+ "]";
	}
	
	
}
