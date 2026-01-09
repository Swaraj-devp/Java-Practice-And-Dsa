package com.nt.array.test02;

public class Array05 {

	//Find the Missing Number in an Array
	
	
	public static void main(String[] args) {
		int[] arr = {1, 2, 4, 5, 6};
        int missing = findMissingNumber(arr);
        
        System.out.println("Missing number: " + missing);
    }

    public static int findMissingNumber(int[] arr) {
        int n = arr.length + 1;
        int totalSum = n * (n + 1) / 2;
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return totalSum - sum;
    
	}
}
