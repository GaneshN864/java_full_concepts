package com.Collection.Map;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class WorkingWithMaps {
	public static void main(String[] args) {
		// Creating a HashMap
		Map<Integer, String> employeesHashMap = new HashMap<>();
		Map<Integer, String> employeesLikedHashMap = new LinkedHashMap<>();
		Map employeesTreeMap = new TreeMap<>();

		Integer[] id = { 101, 102, 104, 103 };
		String[] names = { "Apple", "Dog", "Ball", "Cat" };
		Map<String, String> employeesHashTable = new Hashtable<>();
//	employeesHashTable.put("jf", null);
//	employeesHashTable.put(null, null);
//	employeesTreeMap.put("dfjds", "dfd");
		for (int i = 0; i < names.length; i++) {
			employeesHashMap.put(id[i], names[i]);
			employeesLikedHashMap.put(id[i], names[i]);
			employeesTreeMap.put(id[i], names[i]);

		}

		System.out.println("HashMap      : " + employeesHashMap);
		System.out.println("LinkedHashMap: " + employeesLikedHashMap);
		System.out.println("TreeMap      : " + employeesTreeMap);

		// get value in Map
		System.out.println("\nEmployee 103:" + employeesHashMap.get(103));

		// check if key exist
		System.out.println("Is 101 present?: " + employeesHashMap.containsKey(101));

		// check if a value exist
		System.out.println("Is Dog present?: " + employeesHashMap.containsValue("Dog"));

		// remove an entry
		employeesHashMap.remove(102);
		System.out.println("\nAfter removing 102: " + employeesHashMap);

		// replace value for a key
		employeesHashMap.replace(193, "zebra");
		System.out.println("\nAfter replace 103: " + employeesHashMap);

		// get only keys
		System.out.println("\nKeys  : " + employeesHashMap.keySet());

		// get only keys
		System.out.println("Values: " + employeesHashMap.values());

		// Iterating using entrySer
		System.out.println("\n\nIterating through HashMap");
		for (Map.Entry<Integer, String> entry : employeesHashMap.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}

		// Creating Map.of() version 9 - immutable - null keys and values not allowed -
		// max 10 entries
		Map<Integer, String> map = Map.of(1, "A", 2, "B", 5, "C", 4, "D", 3, "Z");

		// Using Map.ofEntries() - version 9 - immutable we can add more value
		Map<Integer, String> map2 = Map.ofEntries(Map.entry(101, "John"), Map.entry(102, "Maan"),
				Map.entry(103, "Don"));

		// Using Collections.singletonMap() - immutable
		Map<Integer, String> map4 = Collections.singletonMap(101, "joo");

		// copy
		employeesHashMap.clear();
		Map<Integer, String> copy = new HashMap<>(employeesHashMap);
		System.out.println("before: " + copy);
		employeesHashMap.put(1111, "fdf");
		System.out.println("after: " + copy);

		// Using copyOf - immutable - version-10
		Map<Integer, String> map5 = Map.copyOf(employeesHashMap);

	}
}
