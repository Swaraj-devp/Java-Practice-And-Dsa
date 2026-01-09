package com.nt.array02;

public class A16MatrixIsSymmetric {
// Check if a Matrix is Symmetric
	
	public static void main(String[] args) {
		 int[][] matrix = {
		            {1, 2, 3},
		            {2, 5, 6},
		            {3, 6, 9}
		           };
		 
		 
		 boolean isSymmetric = true;
	        int rows = matrix.length;
	        
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < rows; j++) {
	                if (matrix[i][j] != matrix[j][i]) {
	                    isSymmetric = false;
	                    break;
	                }
	            }
	        }
	        if (isSymmetric) {
	            System.out.println("The matrix is symmetric.");
	        } else {
	            System.out.println("The matrix is not symmetric.");
	        }
	}
}
