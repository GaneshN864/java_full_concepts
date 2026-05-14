package trainee.thread;

class SingleTon{
	static private SingleTon singleTon=null;
	private SingleTon() {};
	public static synchronized SingleTon get() {
		if(singleTon ==null) {
			singleTon=new SingleTon();
		}
		return singleTon;
	}
}

class Mythread extends Thread{
	

	public void run() {
		
		System.out.println(SingleTon.get());
	}
	
}
public class singleTonClass {
	public static void main(String[] args) throws InterruptedException {
		Mythread myThread=new Mythread();
		Mythread mythread2=new Mythread();
		
		myThread.start();
		mythread2.start();
		
	}
	
}
