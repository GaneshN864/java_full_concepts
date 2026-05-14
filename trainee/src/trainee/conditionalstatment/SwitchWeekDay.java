package trainee.conditionalstatment;

public class SwitchWeekDay {
	public static void main(String[] args) {
		String day="tuesday";
		switch(day) {
		case "monday","tuesday","wednesday","thursday","friday":System.out.println("Week days");break;
		default:System.out.println("Week end days");
		}
	}
}
