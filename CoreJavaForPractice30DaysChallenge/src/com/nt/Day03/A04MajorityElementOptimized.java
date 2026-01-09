package com.nt.Day03;
public class A04MajorityElementOptimized {
    public static void main(String[] args) {
        int[] arr = { 2, 2, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 1, 2, 2 };
        System.out.println("Majority element: " + findMajorityElement(arr));
    }

    public static int findMajorityElement(int[] arr) {
        int candidate = arr[0], count = 1;

        // Step 1: Find a potential majority candidate
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == candidate) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    candidate = arr[i];
                    count = 1;
                }
            }
        }

        // Step 2: Verify if the candidate appears more than n/2 times
        count = 0;
        for (int num : arr) {
            if (num == candidate) {
                count++;
            }
        }

        return count > arr.length / 2 ? candidate : -1; // Return majority element or -1 if none found
    }
}
