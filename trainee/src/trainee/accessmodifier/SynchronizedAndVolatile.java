package trainee.accessmodifier;


//class thread extends Thread{
//	public void run() {
//		System.out.println("hello");
//	}
//}

public class SynchronizedAndVolatile {
	
	volatile int a=10;
	
	public synchronized void diaplay() {
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		SynchronizedAndVolatile s=new SynchronizedAndVolatile();
//		thread t= new thread();
		s.diaplay();
//		t.start();
		
	
	}

}
