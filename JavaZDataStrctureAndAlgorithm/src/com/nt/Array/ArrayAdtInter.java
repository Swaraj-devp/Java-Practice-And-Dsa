package com.nt.Array;

public interface ArrayAdtInter {

	void insert(int value);

	void delete(int deleteindex);

	// serch the element and retun the index value
	int search(int value);

	int get(int getIndex);

	void traverse();

	void update(int updateIndex, int value);

	int getSize();

}