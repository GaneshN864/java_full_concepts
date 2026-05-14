package trainee.NestedClass;

interface in {
void a();
void b();
}
public class A{
	public static void main(String[] args) {
		in obj1 = new in(){
			public void a() {
				System.out.println("IMP 1 a");
				}
			public void b() {
				System.out.println("IMP 1 b");
			}
		};
		
		in obj2 = new in(){
			public void a() {
				System.out.println("IMP 2 a");
				}
			public void b() {
				System.out.println("IMP 2 b");
			}
		};
		
		
		obj1.a();
		obj2.a();
	}
}