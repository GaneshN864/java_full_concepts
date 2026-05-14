package trainee.builerpattern;

public class MainBuilder {
	public static void main(String[] args) {
		Person p1=new Person.Builder("Ganesh", "ganesh@Gmail.com").build();
		System.out.println(p1);
		Person p2=new Person.Builder("Ganesh", "ganesh@Gmail.com").setAge(21).build();
		System.out.println(p2);
		Person p3=new Person.Builder("Ganesh", "ganesh@Gmail.com").setAge(21).setCityString("Chennai").build();
		System.out.println(p3);
	}
	
}
