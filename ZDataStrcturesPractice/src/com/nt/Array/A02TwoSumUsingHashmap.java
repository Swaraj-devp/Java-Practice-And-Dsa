package com.nt.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class A02TwoSumUsingHashmap {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		int target = 8;

		List<int[]> result = twoSumOptimized(arr, target);


        System.out.println("Pairs of indices:");
        for (int[] pair : result) {
            System.out.println(Arrays.toString(pair)); // Print index pairs
        }

        System.out.println("\nPairs of values:");
        for (int[] pair : result) {
            System.out.println(arr[pair[0]] + " + " + arr[pair[1]] + " = " + target); // Print actual values
        }

	}

	private static List<int[]> twoSumOptimized(int[] arr, int target) {

		Map<Integer, Integer> map = new HashMap<>();
		List<int[]> result = new ArrayList<>();

		for (int i = 0; i < arr.length; i++) {

			int complement = target - arr[i];

			if (map.containsKey(complement)) {

				result.add(new int[] { map.get(complement), i });

			}
			map.put(arr[i], i);
		}

		return result;
	}
}
