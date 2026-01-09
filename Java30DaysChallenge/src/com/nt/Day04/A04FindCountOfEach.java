package com.nt.Day04;

public class A04FindCountOfEach {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 1, 3, 6, 2, 4, 1, 3, 7, 2, 6, 9, 2 };


		int count1 = 0;

		int count2 = 0;

		int count3 = 0;

		int count4 = 0;

		int count7 = 0;

		int count9 = 0;

		int count6 = 0;

		for (int i = 0; i < arr.length; i++) {

			int num = arr[i];

			switch (num) {
			case 1: {
				count1++;

				break;
			}

			case 2: {
				count2++;

				break;
			}

			case 3: {
				count3++;

				break;
			}

			case 4: {
				count4++;

				break;
			}

			case 6: {
				count6++;

				break;
			}
			case 7: {
				count7++;

				break;
			}

			case 9: {
				count9++;

				break;
			}

			default:
				throw new IllegalArgumentException("Unexpected value: " + num);
			}
		}

		System.out.println("Count of 1 is " + count1 + " Count of 2 is :  " + count2 + " Count of 3 is :  " + count3);
		System.out.println("Count of 4 is " + count4 + " Count of 7 is :  " + count7 + " Count of 6 is :  " + count6
				+ "  Count of 9 is :  " + count9);

	}

}
