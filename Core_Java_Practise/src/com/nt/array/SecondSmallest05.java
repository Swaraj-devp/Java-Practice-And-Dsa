package com.nt.array;

public class SecondSmallest05
{

	//second smallest element in array
		
	    public static void main(String[] args) {
	        int[] arr = {2, 8, 1, 7, 5};
	        int min = Integer.MAX_VALUE, secondMin = Integer.MAX_VALUE;
			/*
			 * Both are initialized to Integer.MAX_VALUE, the largest possible integer
			 * value, to ensure they are updated during the comparison process.
			 */      
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] < min) {
	                secondMin = min;
	                min = arr[i];
	            } else if (arr[i] < secondMin && arr[i] != min) {
	                secondMin = arr[i];
	            }
	        }
	        
	        System.out.println("Second smallest element: " + secondMin);
	    }
	}

