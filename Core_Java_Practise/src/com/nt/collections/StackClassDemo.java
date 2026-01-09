package com.nt.collections;

import java.util.Stack;

public class StackClassDemo {

	public static void main(String[] args) {
		
		Stack s = new Stack();
		   s.add(10);
		   s.push(20);
		   s.push(30);
		   s.push(40);
		   
		   Stack s1 =(Stack)s.clone();
		   
		   System.err.println(s1);
		   System.out.println(s);
		   System.out.println(s.search(10));
		   System.out.println(s.pop());
		   System.out.println(s.capacity());
	}
}
