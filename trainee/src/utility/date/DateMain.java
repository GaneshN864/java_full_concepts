package utility.date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateMain {
	public static void main(String[] args) {
		Date current=new  Date();
		System.out.println(current.getMonth());
		
		SimpleDateFormat s1=new SimpleDateFormat("yyyy/MM/dd");
		SimpleDateFormat s2=new SimpleDateFormat("EEEE,MMMM");
		SimpleDateFormat s3=new SimpleDateFormat("HH:mm:ss");
		
		System.out.println(s1.format(current));
		System.out.println(s2.format(current));
		System.out.println(s3.format(current));
	}

}
