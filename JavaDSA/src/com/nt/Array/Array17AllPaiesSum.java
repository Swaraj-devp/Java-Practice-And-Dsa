package com.nt.Array;

import java.util.HashSet;
import java.util.Set;

public class Array17AllPaiesSum {

    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 3, 5, 3};
        int target = 8;

        findPairsWithGivenSum(arr, target);
    }

    public static void findPairsWithGivenSum(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>(); // Set to store elements we've seen
        boolean found = false;

        for (int num : arr) {
            int complement = target - num;

            // If complement exists in the set, we found a pair
            if (seen.contains(complement)) {
                System.out.println("Pair: (" + complement + ", " + num + ")");
                found = true;
            }

            // Add the current element to the set
            seen.add(num);
        }

        if (!found) {
            System.out.println("No pairs found with the given sum.");
        }
    }
}
