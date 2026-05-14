package com.Collection.set;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class WorkingWithSet {
	public static void main(String[] args) {
		String[] alpha= {"A","B","C","D","I","F","G"};
		List<String> list = List.of("kamal","vijay","rajini");
		
		Set<String> hashSet = new HashSet<>();
		Set<String> linkedHashSet = new LinkedHashSet<>();
		Set<String> treeSet = new TreeSet<>();
		
		for(String a: alpha) {
			hashSet.add(a);
			linkedHashSet.add(a);
			treeSet.add(a);
		}
		
		Set<String> immutableSet = Set.of("neha","Rakesh");
		Set<String> unmodifiableSet = Collections.unmodifiableSet(new HashSet<String>(list));
		
		Set<String> hash = new HashSet<String>(list);
		
		System.out.println(hash);
		hash.add("ganesh");
		System.out.println(hash);
		
		System.out.println("HashSet (unordered): "+hashSet);
		System.out.println("LinkedHashSet (insertion order): "+linkedHashSet);
		System.out.println("TreeSet (sorted order): "+treeSet);
		
		System.out.println("immutableSet: "+immutableSet);
		System.out.println("unmodifiableSet: "+unmodifiableSet);
		
		System.out.println("Set Size: "+hashSet.size());
		System.out.println("Contains: "+hashSet.contains("B"));
		
		System.out.println("\nRemove: "+hashSet.remove("C"));
		System.out.println("\nHashSet: "+hashSet);
		
		hashSet.removeAll(list);
		System.out.println(hashSet);
		
		hashSet.addAll(list);
		System.out.println(hashSet);
		
//		System.out.println(list.set(50,"ka")); java.lang.UnsupportedOperationException
		
		
		TreeSet<String> treeSet_reverse = new TreeSet<>(Collections.reverseOrder());
	treeSet_reverse.add("7");
	treeSet_reverse.add("6");
		for(String a:alpha) {
			treeSet_reverse.add(a);
			
		}
		System.out.println(treeSet_reverse.add("4"));
		System.out.println(treeSet_reverse.add("2"));
		System.out.println(treeSet_reverse.add("o"));//
		System.out.println("\ntreeset_reverse: "+treeSet_reverse);
		
		//reversing methods
		
		TreeSet<String> treeSet2 = new TreeSet<>();
		treeSet.addAll(list);
		
		SortedSet<String> reverse_sorted = treeSet2.descendingSet();
		
		System.out.println("\nreverse: "+reverse_sorted);
		
		Comparable c = new Comparable() {

			@Override
			public int compareTo(Object o) {
				// TODO Auto-generated method stub
				return 0;
			}
			
		};
		
		//sorting with comparator
		Comparator<String> descendingNames = new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				
				return o1.compareTo(o2);
			}
			
		};
		
		TreeSet<String> treeSet3 = new TreeSet<>(descendingNames);
		Set<String> treeSet4 = new TreeSet<>(descendingNames);
//		Collections.sort(new List(treeSet3));
		for(String name : alpha) {
			treeSet3.add(name);
		}
		System.out.println("\nSorting with compartor: "+treeSet3);
		
	}
}
