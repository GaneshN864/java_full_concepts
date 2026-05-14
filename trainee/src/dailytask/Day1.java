package dailytask;

public class Day1 {
	public static void main(String[] args) {
		int[] arr = { 80,-1,-4,78,11,23,24,43,34,43,24,43,78,22,77 };
		int max = arr[0], secondmax = Integer.MIN_VALUE;
		for (int i = 1; i < arr.length; i++) {
			if(max<arr[i] && !(max==arr[i])) {
				secondmax=max;
				max=arr[i];
			}
			if(secondmax<arr[i] && !(max==arr[i])) {
				secondmax=arr[i];
			}
		}
		if( secondmax==Integer.MIN_VALUE) {
			System.out.println(-1);
		}else
		System.out.println(secondmax);
	}
}
