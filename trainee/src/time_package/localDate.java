package time_package;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.Date;

public class localDate {
	public static void main(String[] args) {
		LocalDate localDate= LocalDate.now();
		
		System.out.println("Today date: "+localDate);
		
		LocalDate birthDay=LocalDate.of(2004, 6, 8);
		System.out.println("My BirthDay Date: "+ birthDay);
		
		Period dateDiff=Period.between(birthDay,localDate);
		System.out.println("Date Diiference: Year:"+dateDiff.getYears()+" Month :"+dateDiff.getMonths()+" Days :"+dateDiff.getDays());
		
		LocalDate nextMonth=LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.MONDAY));
		System.out.println("Next Monday: "+nextMonth);
		
		LocalDate nextMonthFirstDay=LocalDate.now().with(TemporalAdjusters.firstDayOfNextMonth());
		System.out.println("Next Month First Day: "+nextMonthFirstDay);
		
		
	}

}
