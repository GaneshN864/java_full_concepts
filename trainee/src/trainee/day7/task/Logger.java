package trainee.day7.task;

public class Logger {
	
	private static Logger l=null;
	
	public static Logger getLogger() {
		if(l==null) {
			l=new Logger();
			return l;
		}
		else {
			return l;
		}
	}
	private Logger() {}

}
