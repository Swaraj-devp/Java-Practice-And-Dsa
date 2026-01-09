package com.nt.array02;

public class A09MissingNumber {

	// Find Missing Number in a Consecutive Array
	
	
	public static void main(String[] args) {
		int[] numbers = {1, 2, 4, 5, 6};
        int n = 6; //total numbers

        int sumOfN = n * (n + 1) / 2;
        int sumOfArray = 0;

        for (int num : numbers) {
            sumOfArray += num;
        }

        int missingNumber = sumOfN - sumOfArray;
        System.out.println("Missing number: " + missingNumber);
    }
}
