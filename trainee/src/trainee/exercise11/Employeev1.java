package trainee.exercise11;

import java.io.Serializable;

public class Employeev1 implements Serializable{
	
	private int id;
	private String name;
	private String department;
	
	public Employeev1(int id, String name) {
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Employeev1 [id=" + id + ", name=" + name + "]";
	}
	
	
}
