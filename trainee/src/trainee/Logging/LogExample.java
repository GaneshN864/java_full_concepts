package trainee.Logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogExample {

	public static void main(String[] args) {

		final Logger logger = LogManager.getLogger(LogExample.class);
		try {
			String string = "Ganesh";
			logger.info("{} this is a log using logger.info()of {}", string, string);
			logger.debug("this is the Debug function");
			int a = 10 / 0;
		} catch (Exception e) {
			logger.error("Arithmatic Exception");
		}
	}
}
