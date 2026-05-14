package dailytask;

public class day3 {
	public static void main() {
		int[] num = { 0,0,0,00,01};

		for (int i = 0; i < num.length; i++) {
			for (int j = i + 1; j < num.length; j++) {
				if (num[i] > num[j]) {
					int temp = num[i];
					num[i] = num[j];
					num[j] = temp;
				}
			}
		}
		System.out.println(num[num.length / 2]);

	}

	public static void main(String[] args) {
		int[] num = { 3, 1, 4, 5, 3, 4, 4, 4, 5, 5, 5, 5 };
		int count = 1;

		for (int i = 0; i < num.length; i++) {
			int temp = 1;
			for (int j = i + 1; j < num.length; j++) {
				if ((num[i] == num[j])) {
					temp++;
				}
				if (count < temp)
					count = num[i];
			}
		}
		System.out.println(count);
		main();
	}

}
