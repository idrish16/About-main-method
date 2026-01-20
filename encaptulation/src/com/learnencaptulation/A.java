package com.learnencaptulation;

class Test {
	public static void main(String[] args) {
		System.out.println("hello");
		System.out.println(args[0]);
	}

}

public class A{
	public static void main(String[] args) {
		System.out.println("from here we call main method");
		Test.main(new String[] {"idrish"});
	}
  
}

