package trainee.array;

import java.util.Arrays;

public class BinarySearchMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {2,56,1,4,567};
		Arrays.parallelSort(a);
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.binarySearch(a, 3));
	}

}
