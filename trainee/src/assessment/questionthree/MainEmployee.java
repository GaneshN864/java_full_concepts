package assessment.questionthree;

class Mythread1 extends Thread{
	Employee emp;
	public Mythread1(Employee emp) {
		this.emp=emp;
	}
	public void run() {
		
		emp.calculateSalary(20000);
	}
}

class Mythread2 extends Thread{
	Employee emp;
	public Mythread2(Employee emp) {
		this.emp=emp;
	}
	public void run() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		emp.increamentSalary(500);
	}
}

public class MainEmployee {
	public static void main(String[] args) {
		Employee emp=new Employee("Vicky",10000);
				
		Mythread1 t1=new Mythread1(emp);
		Mythread2 t2=new Mythread2(emp);
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(emp.getSalary());
	}

}
