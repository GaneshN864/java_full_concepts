package trainee.exception.throws_keyword;

import java.io.IOException;

public class ThrowsWithConstructor {

	private int a;

	public ThrowsWithConstructor(int a) throws IOException {
		setA(a);
	}

	public void setA(int a) throws IOException {

		throw new IOException("Age");
	}

	public static void main(String[] args) {
		try {
			ThrowsWithConstructor throwsWithConstructor = new ThrowsWithConstructor(0);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

}
