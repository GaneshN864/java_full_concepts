package time_package;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Set;

public class dateTimeFormatter {
	public static void main(String[] args) {
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy   HH:mm:ss z");
		
		Set<String> zone=ZoneId.getAvailableZoneIds();
		
		System.out.println();
		
		for (String string : zone) {
			ZoneId zoneId=ZoneId.of(string);
			ZonedDateTime zdt=ZonedDateTime.now(zoneId);
			
			System.out.println("\n====Time Zone:"+zoneId+"=====");
			System.out.println("ID: "+zoneId.getId());
			System.out.println("Display Name: " + zoneId.getDisplayName(TextStyle.FULL, Locale.JAPANESE));
			System.out.println(zoneId.getRules().getOffset(zdt.toInstant()).getTotalSeconds());
			System.out.println(formatter.format(zdt));
//			//raw Offset From URC
//			
//			int totalSecond= zoneId.getRules().getOffset(zdt.toInstant()).getTotalSeconds();
//			int hour=totalSecond/3600;
//			int min=Math.abs((totalSecond%3600)/60);
			
			
			
			
		}
		DateTimeFormatter formatter2=DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("Formatter DateTime: "+formatter2.format((LocalDate.now())));
		
		DateTimeFormatter formatter3=DateTimeFormatter.ofPattern("hh:mm:ss");
		System.out.println("Formatter DateTime: "+formatter3.format((LocalTime.now())));
		
		
		DateTimeFormatter formatter4=DateTimeFormatter.ofPattern("dd/MM/YYYY hh:mm:ss");
		System.out.println("Formatter DateTime: "+formatter4.format((LocalDateTime.now())));
		
		
		
		
	}

}
