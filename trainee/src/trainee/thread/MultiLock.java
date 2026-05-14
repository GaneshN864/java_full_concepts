package trainee.thread;

class Multi {
	public synchronized void methodA() throws InterruptedException {
		System.out.println("MethodA");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(3000);
		methodB();
	}

	public synchronized void methodB() throws InterruptedException {
		System.out.println("MethodB");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(2000);
		methodC();
	}

	public synchronized void methodC() throws InterruptedException {
		System.out.println("MethodC");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(2000);
	}
}
class Worker extends Thread{
	Multi locker;
	public Worker(Multi locker) {
		this.locker=locker;
	}
	public void run() {
		try {
			locker.methodA();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

class Worker2 extends Thread{
	Multi locker;
	public Worker2(Multi locker) {
		this.locker=locker;
	}
	public void run() {
		try {
			locker.methodB();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

public class MultiLock {
	public static void main(String[] args) {
		Multi multi=new Multi();
		Worker worker=new Worker(multi);
		Worker2 worker2=new Worker2(multi);
		worker.start();
		worker2.start();
		
		
	}
}
