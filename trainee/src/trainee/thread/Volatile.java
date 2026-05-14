package trainee.thread;


class Writer implements Runnable{
	 static boolean running=true;

	@Override
	public void run() {
		System.out.println("Worker Started.... ");
		while(running) {
			System.out.println("1");
		}
		System.out.println("Worker Stopped....");
	}
	public void stopRunning() {
		running=false;
	}
	
}

public class Volatile {
	public static void main(String[] args) throws InterruptedException {
		Writer worker=new Writer();
		Thread t1=new Thread(worker);
		
		t1.start();
		
//		Thread.sleep(1000);
		System.out.println("Main thread trying to stop writer");
		
		worker.stopRunning();
		
		System.out.println("Main thread stop() called");
	}

}
