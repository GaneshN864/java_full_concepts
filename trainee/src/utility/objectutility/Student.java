package utility.objectutility;

import java.util.Objects;

public class Student {
	private String id;
	private String name;
	private Integer mark;

	public Student(String id, String name, Integer mark) {
		this.id = Objects.requireNonNull(id, "Id cannot be null");
		this.name = Objects.toString(name, "NO-NAME");
		this.mark = mark;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, mark, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(id, other.id) && mark == other.mark && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Student [id=" + Objects.toString(id, "N/A") + ", name=" + Objects.toString(name, "N/A") + ", mark="
				+ Objects.toString(mark, "NO Mark") + "]";
	}

	public static void main(String[] args) {
		Student student = new Student("132", null, null);
		System.out.println("ID: " + student.id);
		System.out.println("Name: " + student.name);
		System.out.println(student);

//		try {
		Student student1 = new Student("1", "vicky", 200);
		System.out.println("ID: " + student1.id);
		System.out.println("Name: " + student1.name);
//		}catch (Exception e) {
//			System.out.println("Enter the correct value");
//		}

	}
}
