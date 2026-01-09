package com.nt.TowerHanoi;

public class TowerHanoiProblem {
	/*
	 * The Tower of Hanoi is a classic recursion-based problem that involves moving
	 * disks from one rod to another while following specific rules. It is a great
	 * example of the divide and conquer strategy in algorithm design.
	 */

	private static void TOH(int n, char source, char helper, char destination) {
		// Base condition
		if (n == 1) {
			System.out.println("Move disk 1 from " + source + " to " + destination);
			return;
		}

		// Move (n-1) disks from source to helper using destination as auxiliary
		TOH(n - 1, source, destination, helper);

		// Move the nth disk from source to destination
		System.out.println("Move disk " + n + " from " + source + " to " + destination);

		// Move (n-1) disks from helper to destination using source as auxiliary
		TOH(n - 1, helper, source, destination);
	}

	public static void main(String[] args) {
		int n = 3; // Number of disks
		TOH(n, 'A', 'B', 'C');
	}
}
