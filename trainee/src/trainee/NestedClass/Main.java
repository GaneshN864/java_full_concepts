package trainee.NestedClass;

//import trainee.NestedClass.NonStaticNestedClass.Branch;

//import trainee.NestedClass.StaticNestedClass.Branch;

public class Main {
	public static void main(String[] args) {
		// static nested class if inner class is private we cannot access from outside
		// of the class
//		StaticNestedClass.Branch snc=new StaticNestedClass.Branch("Vadapalani","chennai");
//		snc.displayDetails();
//		
//		Branch branch2=new StaticNestedClass.Branch("Vadapalani","chennai");
//		branch2.displayDetails();
//		
//		Branch branch3=new Branch("Vadapalani","chennai");
//		branch2.displayDetails();

		// non-static inner class
//		NonStaticNestedClass nsnc=new NonStaticNestedClass();
//		NonStaticNestedClass.Branch branch=nsnc.new Branch("vandavasi","TVMalai");
//		branch.displayDetails();

//		Branch branch2=nsnc.new Branch("vandavasi","TVMalai");
//		branch2.displayDetails();

		// local inner class

		LocalInnerClass lic = new LocalInnerClass();
		lic.localService("vicky", 10000);

		// anonymous Class
		AnonymousClass ac=new AnonymousClass();
		ac.localService("vicky", 2000);
//		ob.loanProcess();
		
	}

}
