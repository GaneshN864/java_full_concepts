package trainee.thread;

import java.util.concurrent.atomic.AtomicInteger;

class Counter{
	AtomicInteger count=new AtomicInteger(0);
	public void increase() {
		count.incrementAndGet();
	}
}

class NewThread extends Thread{
	Counter counter;
	public NewThread(Counter c) {
		counter=c;
	}
	
	public void run() {
		for (int i = 1; i <=1000; i++) {
			counter.increase();
//			System.out.println(Thread.currentThread().getName());
		}
	}
}

public class ThreadManagement {
	public static void main(String[] args) throws InterruptedException {
		Counter counter=new Counter();
		NewThread t1=new NewThread(counter);
		NewThread t2=new NewThread(counter);
		
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println(counter.count);
		
	}

}
