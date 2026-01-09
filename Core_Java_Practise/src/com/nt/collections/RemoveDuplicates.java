package com.nt.collections;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class RemoveDuplicates {

	 //remove duplicates from list and display (insertion order should not change)
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(7);
		al.add(5);
		al.add(16);
		al.add(7);
		al.add(16);
		
		
		
		 LinkedHashSet<Integer> set = new LinkedHashSet<>(al);
		   al.clear();
	        al.addAll(set);

	        for (Integer num : al) {
	            System.out.println(num);
	        }
	    
		}
}
