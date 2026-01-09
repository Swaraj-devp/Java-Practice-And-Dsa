package com.nt.pointer;

import java.util.Scanner;

public class Pointer {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			// refernce varible means that store
			// rfernce means address and it is also called pointer

//		 String str =new String();
//		 
//		 System.out.println(str.isBlank());
//		 

			Node node1 = new Node(34);

			System.out.println(node1.data);

			System.out.println(node1.next);

			Node node2 = new Node(667);

			// node1 ke next mai node2 ka ddress store kiya hai
			node1.next = node2;

			System.out.println(node1.next.data);

			// System.out.println(node2.hashCode());

			
			//Values 
			int x = 45;

			int y = x;

			System.out.println(x);

			System.out.println(y);

			y = 90;

			System.out.println(x);

			System.out.println(y);
			
			//refernce
			
			
			Node node3 = new Node(12);
			
			
			Node node4 =node3;
			
			
			System.out.println(node3.data);
			
			System.out.println(node4.data);
			
			node2.data=55;
			
			System.out.println(node3.data);
			System.out.println(node4.data);
			
		}
	}
}
