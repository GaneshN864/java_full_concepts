package com.Collection.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class WorkingWithCollectionsMethods {
	public static void main(String[] args) {
		// 1.create a list
		List<String> list = new ArrayList<>();
		list.add("ball");
		list.add("apple");
		list.add("cat");
		list.add("dog");
		list.add("ball"); // Duplicate added

		System.out.println("Original list: " + list);

		// 2. Sorting
//		Collections.sort(list);
		System.out.println("\nAfter sorting: " + list);

		// 3. Binary Serach(list must be sorted)
		int index = Collections.binarySearch(list, "bbl");
		System.out.println("Index of dog: " + index);

		// 4.Reverse method

		Collections.reverse(list);
		System.out.println(list);

		// 5.Shuffle List (Randomize Order)
		System.out.println("Before Suffule: " + list);
//		Collections.shuffle(list);
		Random r = new Random(5);
		Collections.shuffle(list, r);// generate the same shfulled order every time
		System.out.println("after shuffle: " + list);

		// 6. Rotate List
		System.out.println("Before Rotate: " + list);
		Collections.rotate(list, 2);
		Collections.rotate(list, -2);// if you give -ve it will do left to right, +ve it will do right to left
		System.out.println(list);

		// 7. Min and Max
		System.out.println("Min Value: " + Collections.min(list));
		System.out.println("Max Value: " + Collections.max(list));

		// 8. Frequency of element
		int freq = Collections.frequency(list, "ball");
		System.out.println("Ball occured: " + freq + " times");

		// 9. disjoint check (no commn elements)
		// if any common present return false
		List<String> list2 = Arrays.asList("apple", "date", "Cherry");
		boolean disjointResult = Collections.disjoint(list, list2);
		System.out.println("List and list2 disjoint? " + disjointResult);// false

		// 10. Fill list(replace all elements)
		List<String> fillList = new ArrayList<>(Arrays.asList("apple", "date", "Cherry"));
		Collections.fill(fillList, "Filled");
		System.out.println("After filled: " + fillList);

		// 11. copy from one list to another(destination must be same size or larger)
		List<String> src = Arrays.asList("a", "b", "c");
		List<String> dest = new ArrayList<>(Arrays.asList("1", "2", "3"));

		System.out.println("\nDestination Before Copy: " + dest);
		Collections.copy(dest, src);
		System.out.println("Destination After Copy: " + dest);

		// 12. unmodifiable list(Immutable)
		List<String> immutableList = Collections.unmodifiableList(list);
		System.out.println("\nImmutable list: " + immutableList);
		// ImmutableList.add("Test");
		// Throws UnsupportedOperationException

		// 13.Synchronized List
		List<String> sync = Collections.synchronizedList(new ArrayList<>(list));

		System.out.println("synchronized list : " + sync);

		// 14. Singleton
		List<String> singleton = Collections.singletonList("only one");

		System.out.println("single tone list : " + singleton);

	}
}
