package com.nt.array.test01;

import java.util.HashSet;
import java.util.Set;

public class Demo08 {

	//write a program  to remove duplicates element from array\
	
	public static void main(String[] args) {
		
		int []arr= {1,2,3,4,5,6,7,8,9,1,2,3,4,5,6,7,8,9,1,2,12,34,56,77,88};
		
		Set<Integer>uniqueset=new HashSet<Integer>();
		
		for (Integer number : arr) {
			uniqueset.add(number);
			
			
		}
		System.out.println(uniqueset);
		
	}
}
