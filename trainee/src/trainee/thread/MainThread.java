package trainee.thread;

class RunnableThread1 implements Runnable{
	public void run() {
		for(int i=0;i<=20;i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}
}


public class MainThread {
	public static void main(String[] args) {
//		MyThread t1=new MyThread();
//		MyThread t2=new MyThread();
//		t1.start();
//		t2.start();
		
		//Runnable Interface

		RunnableThread1 t3=new RunnableThread1();
		RunnableThread1 t4=new RunnableThread1();
		RunnableThread1 t5=new RunnableThread1();
		
		Thread t1=new Thread(t3);
		Thread t2=new Thread(t4);
		Thread t6=new Thread(t5);
		
		t1.start();
		t2.start();
		t6.start();
			
	
	
	
	}

}
