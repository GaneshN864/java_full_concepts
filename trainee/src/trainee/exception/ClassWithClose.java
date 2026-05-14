package trainee.exception;

public class ClassWithClose implements AutoCloseable {
	private String server;

	public ClassWithClose(String server) {
		this.server = server;
		System.out.println("Connection to server " + server);
	}

	public void sendData(String data) {
		System.out.println("Sending data to server " + server + " Data " + data);
	}

	@Override
	public void close(){
		System.out.println("Closing the server " + server);
	}

	public static void main(String[] args) {
		ClassWith classWith=new ClassWith();
		ClassWithClose classWithClose = new ClassWithClose("Tomcat");
		
		
		try (classWithClose;classWith) {
			classWithClose.sendData("HI");
			String string=null;
			string.charAt(0);
			classWithClose.sendData("Hello");
			
		} catch (Exception e) {
			System.out.println("I am Catch");
			e.printStackTrace();
//			Throwable throwable[]=e.getSuppressed();
//			if(throwable.length>0) {
//				System.err.println("Suppressed Exception While closing Resourses");
//				for(Throwable sup:throwable) {
//					System.err.println(sup);
//				}
//			}

		}
		System.out.println("Main I am Still Running");
	}

}

class ClassWith implements AutoCloseable{

	@Override
	public void close(){
		System.out.println("Just Close");
		String string=null;
		string.charAt(0);
//		System.out.println("Just Close");
		
	}
	
}
