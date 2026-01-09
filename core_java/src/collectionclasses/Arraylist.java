package collectionclasses;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
     
		ArrayList al =new ArrayList();
		al.add(10);
		al.add("swaraj");
		al.add(20);
		al.add("swara");
		al.add(30);
		al.add(40);
		
		
		al.remove(2);
		System.out.println(al);
		
		ArrayList al1=new ArrayList(al);
		al1.add(50);
		
		System.out.println(al1);
		
		
	}

}
/*
 * the class we want multiple to group of multiple object into single unit and
 * we want to allow duplicates and want to preserve insertion order and we want
 * to to perform read operation on that grouped data
 */