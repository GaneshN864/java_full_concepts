package trainee.thread;

import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Semophare {
	public static void main(String[] args) {
		Semaphore s1=new Semaphore(3,true);
		
		for (int i = 0; i<10; i++) {
			new Thread(new MyNewThread(s1)).start();;
		}
	}
}

class MyNewThread extends Thread{
	private final Semaphore semaphore;
	public MyNewThread(Semaphore semaphore) {
		this.semaphore=semaphore;
	}
	public void run() {
		try {
			if(semaphore.tryAcquire(1,TimeUnit.SECONDS)) { 
				System.out.println(Thread.currentThread().getName() +"Is Working");
				Thread.sleep(1000);
				System.out.println(Thread.currentThread().getName() +"Is Finished");
			}else {
				System.out.println(Thread.currentThread().getName()+" Did not get The permits");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			semaphore.release();
		}
	}
}