package trainee.day5.task;

public interface BonusEligibility {
	
	default double calculateBouns(double salary) {
		logCalculate();
		return (0.1*salary);
	}
	
	static void printBounsPolicy() {
		System.out.println("Dont waste your salary");
	}
	private void logCalculate() {
		System.out.println("login bonus calculation");
	}
}
