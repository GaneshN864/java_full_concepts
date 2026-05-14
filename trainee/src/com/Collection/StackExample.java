package com.Collection;

import java.util.Stack;

public class StackExample {
public static void main(String[] args) {
	Stack<String> stack = new Stack<>();
	
	stack.push("dinga");
	stack.push("manga");
	stack.push("sanga");
	stack.push("junga");
	
	System.out.println("Stack after push: "+ stack);
	
	System.out.println("Top Element (peek): "+stack.peek());
	
	System.out.println("\nPooped: "+stack.pop());
	System.out.println("Sack after pop: "+stack);
	
	System.out.println("Is staeck empty?: "+stack.isEmpty());
	System.out.println("\n\n");
	System.out.println(stack.get(2));
	stack.set(2, "kamal");
	System.out.println(stack);
	for(String s:stack) {
		System.out.println(s);
	}
}
}
