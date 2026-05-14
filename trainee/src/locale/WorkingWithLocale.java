package locale;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;

public class WorkingWithLocale {
	public static void main(String[] args) {
		Locale[] locales= {
				Locale.UK,
				Locale.US,
				Locale.FRANCE,
				Locale.JAPAN,
				new Locale.Builder().setLanguage("en").setRegion("IN").build()
				
		};
		double amount=12345.56;
		Date today=new Date();
		for (Locale locale : locales) {
			System.out.println("\n====Locale: "+locale.getDisplayName());
			
			DateFormat df=DateFormat.getDateInstance(DateFormat.LONG,locale);
			
			System.out.println("Date: "+df.format(today));
			
			NumberFormat nf=NumberFormat.getNumberInstance(locale);
			System.out.println("Number: "+nf.format(amount));
			
			NumberFormat currency=NumberFormat.getCurrencyInstance(locale);
			System.out.println("AMOUNT: "+currency.format(amount));
			
		}
	}
}
