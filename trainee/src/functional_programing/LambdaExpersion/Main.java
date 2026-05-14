package functional_programing.LambdaExpersion;

import java.util.Comparator;

public class Main {
	public static void main(String[] args) {
		Thread t = new Thread(new Runnable() {
			public void run() {
				System.out.println("hi hello");
			}
		});
		t.start();
		Comparable<Integer> comparable=(Integer I)-> {return I;};
		Comparable<Integer> comparable1=(I)-> {return I;};
		Comparable<Integer> comparable2=(I)->  I;
		
		Comparator<String> comparator=(s1,s2)-> s1.compareTo(s2);
		
	
		Runnable r=()->{
			System.out.println("Runnable lAMBDA experssion");
		};
	
		Thread t1=new Thread(r);
		t1.start();
		
		
		Thread t2=new Thread(()->{System.out.println("I am thread 2");});
		t2.start();
		
		
		Thread t3=new Thread(get());
		t3.start();
		
	}
	public static Runnable get() {
		return new Runnable() {
			public void run() {
				System.out.println("I am From another method");
			}
		};
	}
}
