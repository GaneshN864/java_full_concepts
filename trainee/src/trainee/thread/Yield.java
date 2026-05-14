package trainee.thread;
class yieldThread extends Thread{
	public yieldThread(String name) {
		super(name);
	}
	public void run() {
		for(int i=0;i<=20;i++) {
			System.out.println(getName()+" "+i);
			
		}
	}
}
public class Yield {
	public static void main(String[] args) {
		yieldThread t1=new yieldThread("Thread without yield");
		yieldThread t2=new yieldThread("Thread with yield");
		
		t1.start();
		t2.start();
	}

}
