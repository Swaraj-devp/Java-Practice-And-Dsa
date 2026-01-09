package com.nt.array.test;

import java.util.HashSet;
import java.util.Set;

public class Array08 {

	public static void main(String[] args) {
		
		//write a program  to remove duplicates element from array\
		
		int []arr= {1,2,2,2,3,4,5,6,7,3,4,5,6,7,8,9};
		
		Set<Integer>uniquesSet=new HashSet<Integer>();
		
		for (int number : arr) {
			
			uniquesSet.add(number);
		}
		
		System.out.println(uniquesSet);

		

	}

}
