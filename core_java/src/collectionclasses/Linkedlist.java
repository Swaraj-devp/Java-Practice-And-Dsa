package collectionclasses;

import java.util.LinkedList;

public class Linkedlist {

	public static void main(String[] args) {
     
		LinkedList l =new LinkedList();
		
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		
		l.remove(0);
		
		System.out.println(l);
	}

}

/*
 * //we use linked list class when we want to allow duplicates , insertion order
 * want to preserve and we want to perform more update operations on stored data
 */