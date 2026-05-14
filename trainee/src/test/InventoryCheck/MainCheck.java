package test.InventoryCheck;

import java.util.Arrays;

public class MainCheck {
	public static void main(String[] args) {

//		String[] strings = { "123", "234", "13578" };
		String[] strings = { "123", "234", "13578", "Vicky" };

		validateAndSort(strings);

	}

	public static void validateAndSort(String[] str) {
		int sort[] = new int[str.length], j = 0;
		for (int i = 0; i < str.length; i++) {
			try {
				try {
					int newInt = Integer.parseInt(str[i]);
					sort[j++] = newInt;
				} catch (NumberFormatException e) {
					throw new InvalidQuantityException("Check the List invalid Data is present in the list: " + str[i]);
				}
			} catch (InvalidQuantityException e) {
				System.out.println(e.getMessage());
			}
		}
		Arrays.sort(sort, 0, j);
		for (int i = 0; i < j; i++) {
			System.out.println(sort[i]);
		}
	}

}
