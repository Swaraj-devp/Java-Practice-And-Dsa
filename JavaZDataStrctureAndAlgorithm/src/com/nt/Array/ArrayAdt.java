package com.nt.Array;

public class ArrayAdt implements ArrayAdtInter {

	// array to store data

	private int[] array;
	// size :size of actual array

	private int size;

	// capacity of array

	private int index;

	public ArrayAdt(int size) {

		this.size = size;
		this.array = new int[this.size];

		this.index = 0;

	}

	// insert operations

	@Override
	public void insert(int value) {

		if (index == this.size) {

			System.out.println("Array is Full");
			return;
		}

		array[index] = value;

		index++;

	}

	// delete

	@Override
	public void delete(int deleteindex) {

		if (deleteindex < 0 || deleteindex >= index) {

			System.out.println("Invalid Index");
			return;
		}
		for (int i = deleteindex; i < index - 1; i++) {

			array[i] = array[i + 1];
		}

		index--;

	}

	// serch the element and retun the index value
	@Override
	public int search(int value) {

		int indexResult = -1;

		for (int i = 0; i < index; i++) {

			if (array[i] == value) {

				indexResult = i;
				break;
			}
		}

		return indexResult;
	}

	// get the data

	@Override
	public int get(int getIndex) {

		if (getIndex < 0 || getIndex >= this.index) {

			System.out.println("Invalid Index");
		}

		return array[getIndex];
	}

	// traversal

	@Override
	public void traverse() {

		for (int i = 0; i < this.index; i++) {

			System.out.println(array[i]);
		}

		System.out.println();
	}

	// update operation

	@Override
	public void update(int updateIndex, int value) {

		if (updateIndex < 0 || updateIndex >= index) {

			System.out.println("Invalid Index");

			return;
		}

		array[updateIndex] = value;
	}

	// get the size

	@Override
	public int getSize() {

		return this.index;
	}

}
