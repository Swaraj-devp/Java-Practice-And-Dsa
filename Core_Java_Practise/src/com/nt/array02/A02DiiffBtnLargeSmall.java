package com.nt.array02;

public class A02DiiffBtnLargeSmall {

	// Find the Difference Between the Largest and Smallest Element in an Array
	
	
	public static void main(String[] args) {
		
		int[]numbers= {11,21,31,41,51,61,71,81,91,69,54,78,46,45,12};
		
		int max=numbers[0];
		int min=numbers[0];
		
		for (int num : numbers) {
			
			if (num > max) {
				 max = num;
			}if (num < min) {
                min = num;
            }
        }

        int difference = max - min;
        System.out.println(max+" - "+min);
       
        System.out.println("Difference between largest and smallest: " + difference);
    }
}

