package com.nt.Array;

public class A03MaxSumSubArrayKdnAlgorithm {
    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        findMaxSubArray(nums);
    }

    public static void findMaxSubArray(int[] nums) {
        int maxSum = nums[0], currentSum = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStart = i; // Start a new subarray
            } else {
                currentSum += nums[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart; // Update start index
                end = i; // Update end index
            }
        }

        // Print the maximum sum
        System.out.println("Maximum Subarray Sum: " + maxSum);

        // Print the subarray
        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
