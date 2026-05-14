package trainee.thread;

import java.util.Arrays;

class Main {

	public static void display() {
		System.out.println("Inside the Main method"+Thread.currentThread().getName());
	}
}

public class AnonymousClass {
	static Runnable r1=new Runnable() {
		public void run() {
			System.out.println("I am Thread"+Thread.currentThread().getName());
			Main.display();
		}
	};


	public static void main(String[] args) {
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r1);
		Thread t3 = new Thread(r1);
		t1.start();
		t2.start();
		t3.start();
	}

}