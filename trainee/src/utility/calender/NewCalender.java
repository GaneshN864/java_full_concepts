package utility.calender;

import java.text.SimpleDateFormat;

import java.util.Calendar;
import java.util.Date;


import utility.stringtokenizer.newStringTokenizer;

public class NewCalender {
	public static void main(String[] args) {
		Calendar calendar=Calendar.getInstance();
		System.out.println(calendar);
		System.out.println(calendar.get(calendar.YEAR));
		System.out.println(calendar.YEAR);
		
		
		SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/YYYY");
		
//		calendar.add(calendar.MONTH,2);
//		Date dateplus=calendar.getTime();
//		System.out.println(dateplus);
//		System.out.println(simpleDateFormat.format(dateplus));
		
		
		Date date=new Date(2004,6,8);
		
		calendar.set(calendar.YEAR, date.getYear());
		calendar.set(calendar.MONTH, date.getMonth());
		calendar.set(calendar.DATE, date.getDate());
		
		Calendar calendar2=Calendar.getInstance();
		
		int age=calendar.get(calendar.YEAR)-calendar2.get(calendar2.YEAR);
		System.out.println(Math.abs(age));
		
		Date date2=new Date();
		
		long diffInMillis=date.getTime()-date2.getTime();
		long diffInDays=diffInMillis/(1000*60*60*24);
		System.out.println(diffInDays);
		
		int compareDate=date.compareTo(date2);
		if(compareDate>0) {
			System.out.println(simpleDateFormat.format(date2)+ "is after current date");
		}else if(compareDate<0) {
			System.out.println(simpleDateFormat.format(date2)+ "is before current date");
		}else {
			System.out.println(simpleDateFormat.format(date2)+ "same date");
		}
		
	}

}
