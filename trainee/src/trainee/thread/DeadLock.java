package trainee.thread;

public class DeadLock {

	static Object obj1 = new Object();
	static Object obj2 = new Object();

	public static void main(String[] args) {
		Thread t1 = new Thread() {
			public void run() {
				synchronized (obj1) {
					System.out.println("Thread1");
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					synchronized (obj2) {
						System.out.println("Thread2 lock");
					}

				}
			}
		};

		Thread t2 = new Thread() {
			public void run() {
				synchronized (obj2) {
					System.out.println("Thread2");
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					synchronized (obj1) {
						System.out.println("Thread1 lock");
					}

				}
			}
		};

		t1.start();
		t2.start();
	}

}
