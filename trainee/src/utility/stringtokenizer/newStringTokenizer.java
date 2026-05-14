package utility.stringtokenizer;

import java.util.StringTokenizer;

public class newStringTokenizer {
	public static void main(String[] args) {
		String str1 = "THis is a test value";
		String str2 = "Rajesh,Arun,,Divya,Varun";

		StringTokenizer stringTokenizer = new StringTokenizer(str1);
		while (stringTokenizer.hasMoreTokens()) {
			System.out.println(stringTokenizer.nextToken());
		}
		System.out.println(".....................................................");
		StringTokenizer stringTokenizer2 = new StringTokenizer(str2, ",");
		while (stringTokenizer2.hasMoreTokens()) {
			System.out.println(stringTokenizer2.nextToken());
		}
		System.out.println(".....................................................");
		String[] strings=str2.split(",");
		System.out.println(strings.length);
		for (String string : strings) {
			System.out.println(string);
		}
	}

}
