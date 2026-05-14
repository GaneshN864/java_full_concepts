package time_package;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class localTime {
	public static void main(String[] args) {
		LocalTime now=LocalTime.now();
		System.out.println("Current Time:"+now);
		
		
		LocalTime localTime=LocalTime.of(12, 12,24);
		System.out.println("Random Time: "+localTime);
		
		Duration workingDuration=Duration.between(now, localTime);
		System.out.println("Gap: Hour: "+workingDuration.toHours()+" Min"+(workingDuration.toMinutes()%60));
		
		LocalDateTime current=LocalDateTime.now();
		System.out.println(current);
		
		Instant instant=Instant.now();
		System.out.println(instant);
	}

}
