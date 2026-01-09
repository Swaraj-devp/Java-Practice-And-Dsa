package com.Task70;

import java.util.HashSet;

public class Demo {
// Create HashSet of Integers and display data
	public static void main(String[] args) {

		HashSet<Integer> h =new HashSet<Integer>();
	
		h.add(10);
		h.add(20);
		h.add(30);
		h.add(40);
		h.add(50);
		
		
		System.out.println(h);
	for(Integer num :h) {
		System.out.println(num.hashCode());
		
        }
	}

}
