package trainee.thread;

//class MyThreadNew{}

public class Conflict {

	static Runnable r1 = new Runnable() {

		@Override
		public void run() {
			for (int i = 0; i <20; i++) {
				System.out.println(Thread.currentThread().getName());
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		

		}
	};
	static Runnable r2 = new Runnable() {

		@Override
		public void run() {
			for (int i = 0; i <20; i++) {
				System.out.println(Thread.currentThread().getName());
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		}
	};
	
	public static void main(String[] args) {
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		t1.start();
		t2.start();
	}

}
