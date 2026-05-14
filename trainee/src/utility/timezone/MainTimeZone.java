package utility.timezone;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class MainTimeZone {
	public static void main(String[] args) {
		String[] zone = { "Asia/kolkata", "America/New_York","Euproe/London" };

		Date currentDate = new Date();
		SimpleDateFormat str1=new SimpleDateFormat("dd/MM/yyyy  hh:mm:ss");
		for (String string : zone) {
			TimeZone tz=TimeZone.getTimeZone(string);
			System.out.println(str1.format(currentDate));
			str1.setTimeZone(tz);
			System.out.println("ID: "+tz.getID());
			System.out.println("Dispaly name: "+tz.getDisplayName());
			
			
		}
	}

}
