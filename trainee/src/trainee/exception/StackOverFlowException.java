package trainee.exception;

public class StackOverFlowException {
	public static void main(String[] args) {
		method1();
	}
	public static void method1() {
		method1();
	}
}
