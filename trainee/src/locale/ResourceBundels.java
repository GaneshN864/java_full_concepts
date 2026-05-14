package locale;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class ResourceBundels {
	public static void main(String[] args) {
		Locale locale=null;
		String filename="locale.Message";
		ResourceBundle rb=null;
		
		try (Scanner scanner=new Scanner(System.in)){
			System.out.print("Enter the language you want: ");
			String language=scanner.nextLine();
			
			if(language.equalsIgnoreCase("TAMIL")) {
				locale=new Locale.Builder().setLanguage("tn").setRegion("IN").build();
			}else if (language.equalsIgnoreCase("Franch")) {
				locale=Locale.FRANCE;
			}else if (language.equalsIgnoreCase("USENglish")) {
				locale=Locale.US;
			}else {
				locale=Locale.getDefault();
			}
			
			
			rb=ResourceBundle.getBundle(filename,locale);
			
			System.out.println("WELCOME: " + rb.getString("welcome"));
			System.out.println("BYE: "+rb.getString("bye"));
			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}
