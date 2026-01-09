package collectionclasses;


import java.util.Vector;
public class Vector1 {

	public static void main(String[] args) { 
		
		Vector v =new Vector();
		
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		
		System.out.println(v);
		
	}

}

/*
 * vector class we want allow duplicates ,insertion order must be preserved and
 * when we want to perform more read operation on sorted data 
 */ 