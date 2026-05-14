package com.Collection.set;
class A<i>{
	 void m(i a) {
		System.out.println(a);
	}
}

public class TestGeneric extends A<Integer>{
public static void main(String[] args) {
	A<Boolean> a = new A<Boolean>();
	a.m(true);
	TestGeneric t = new TestGeneric();
	t.m(213);
}
}
