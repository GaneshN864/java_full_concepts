package trainee.thread;

public class ThreadPriority {
	
	static Runnable r1=new Runnable() {
		
		@Override
		public void run() {
			for (int i = 0; i <500; i++) {
				System.out.println(Thread.currentThread().getName());
			}
			
		}
	};
	
	public static void main(String[] args) {
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r1);
		t1.setPriority(9);
		t2.setPriority(Thread.MAX_PRIORITY);
		
		
		t1.start();
		t2.start();
	}

}
