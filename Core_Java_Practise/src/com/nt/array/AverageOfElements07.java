package com.nt.array;

public class AverageOfElements07 {

	//Find the average of elements in an array
	
	 public static void main(String[] args) {
	        int[] arr = {2, 8, 1, 7, 5};
	        int sum = 0;
	        
	        for (int num : arr) {
	            sum += num;
	        }
	        
	        double average = (double) sum / arr.length;
	        System.out.println("Average of elements: " + average);
	    }
	
}
