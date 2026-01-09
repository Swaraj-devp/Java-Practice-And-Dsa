package com.nt.Pattern02;

public class A20Sprint {

	public static void main(String[] args) {
		
	int height =5;
	
	 int i, j; 
	    for (i = 0; i < height; i++) 
	    { 
	        for (j = 0; j < height; j++)  
	        { 
	            if ((i == 0 || i == height / 2  || i == height - 1)) 
	                System.out.print(i); 
	            else if (i < height / 2 && j == 0) 
	                System.out.print(i); 
	            else if (i > height / 2 && j == height - 1) 
	                System.out.print(i); 
	            else
	                System.out.print(" "); 
	        } 
	        System.out.printf("\n"); 
	    } 
	} 
}
