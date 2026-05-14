package trainee.oops.polymorphisum;

public class MethodOverLoading {
	static void add(double a) {
		System.out.println(a);
	}
	static void add(float a) {
		System.out.println(a+1);
	}
	static void add(long a) {
		System.out.println("long");
	}
	static void add(short a) {
		System.out.println(a+1);
	}
	public static void main(String[] args) {
		add(10);
		int a=20;
		add(a);
	}

}
