package com.nt.array;

public class SpecificElementArray14 {
	
//Check if an Array Contains a Specific Element
	public static void main(String[] args) {
		int[]numbers= {1,5,2,4,6,3,9,8,11};
		int searchElement=8;
		boolean found=false;
		
		for (int i : numbers) {
			
			if (i==searchElement) {
				found =true;
				break;
			}
		}
	   if (found) {
            System.out.println(searchElement + " is in the array.");
        } else {
            System.out.println(searchElement + " is not in the array.");
        }
    }
	
}
