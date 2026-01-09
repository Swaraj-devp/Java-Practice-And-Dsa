package com.nt.array02;

public class A15SumOfMatrix {
//Find the Sum of All Elements in a Matrix
	public static void main(String[] args) {
		 int[][] matrix = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };
		 
		 
		 int sum = 0;
	        
	        for (int[] row : matrix) {
	            for (int elem : row) {
	                sum += elem;
	            }
	        }
	        
	        System.out.println("Sum of all elements in the matrix: " + sum);
	    
	}
}
