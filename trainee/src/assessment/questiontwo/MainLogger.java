package assessment.questiontwo;

class Mythread extends Thread{
	FileLogWriter flw;
	public Mythread(FileLogWriter flw) {
		this.flw=flw;
	}
	public void run() {
		try {
			flw.writeLog(Thread.currentThread().getName()+" Writing");
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}

public class MainLogger {
	public static void main(String[] args) {
		FileLogWriter f=new FileLogWriter();
		Mythread t1=new Mythread(f);
		Mythread t2=new Mythread(f);
		Mythread t3=new Mythread(f);	
		
		t1.start();
		t2.start();
		t3.start();
	}

}
