package com.nt.array02;

import java.util.HashSet;

public class A13UnionIntersection {

	//find the Union and Intersection of Two Arrays
	public static void main(String[] args) {
		
			
				int[] array1 = {1, 2, 3, 4, 5};
			    int[] array2 = {4, 5, 6, 7, 8};
			
			   
			    HashSet<Integer> unionSet = new HashSet<>();
			  
			    
			    
			    HashSet<Integer> intersectionSet = new HashSet<>();
			
			   
			    for (int num : array1) {
			        unionSet.add(num);
			    }
			
			   
			    for (int num : array2) {
			       
			        unionSet.add(num);
			       
			        for (int value : array1) {
			            if (num == value) {
			                intersectionSet.add(num);
			            }
			        }
			    }
			
			    System.out.println("Union of the two arrays: " + unionSet);
			    System.out.println("Intersection of the two arrays: " + intersectionSet);
			}
}
