package trainee.conditionalstatment;

public class GreatestOfThree {
	public static void main(String[] args) {
		int a=10,b=20,c=30,l;
		if(a>b && a>c) {
			l=a;
		}
		else if(b>c && b>a) {
			l=b;
		}
		else {
			l=c;
		}
		System.out.println("The greatest one is "+l);
	}
}
