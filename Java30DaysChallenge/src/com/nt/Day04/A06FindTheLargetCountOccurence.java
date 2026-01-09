package com.nt.Day04;

public class A06FindTheLargetCountOccurence {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 1, 3, 6, 2, 4, 4, 4, 4, 4, 4, 4, 4, 4, 1, 3, 7, 2, 6, 4, 9, 2, 2, 2, 2, 4 };

		int maxCount = 0;
		int most = 0;

		int target = 4;

		int lastIndex = -1;

		int firstIndex = -1;
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = i; j < arr.length; j++) {

				if (arr[i] == arr[j]) {

					count++;

				}

			}
			if (maxCount < count) {

				maxCount = count;
				most = arr[i];

			}

			if (arr[i] == target) {

				lastIndex = i;
			}

			if (arr[i] == target) {

				firstIndex = i;
				break;
			}

		}

		System.out.println("First Index is of target element  : " + firstIndex);

		System.out.println("LAST iNDEX IS of target element : " + lastIndex);

		System.out.println(maxCount + " " + most);

	}

}
