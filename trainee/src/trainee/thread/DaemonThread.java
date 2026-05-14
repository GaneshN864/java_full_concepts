package trainee.thread;

class Thread1 extends Thread {
	public Thread1() {
		setDaemon(true);
	}

	public void run() {
		while (true) {
			System.out.println("from Daemond Still Running");
			try {
				Thread.sleep(100);
			} catch (Exception e) {
			}
		}
	}
}

class Thread2 extends Thread {
	public void run() {

		System.out.println("Normal Thread");
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}

public class DaemonThread {
	public static void main(String[] args) {
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
		
		
		t1.start();
		t2.start();
	}

}
