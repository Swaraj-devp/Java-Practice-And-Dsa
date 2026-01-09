package com.nt.collections;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorDemo {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();  // Raw type without generics

        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

       
        ListIterator<Integer> i = al.listIterator(); 
        System.out.println("Forward Traversal:");
        while (i.hasNext()) {
            int a =  i.next();
            System.out.println("Next element: " + a);
            if (a == 20) {
                i.add(25); 
            }
            if (a == 30) {
                i.remove();  
            }
        }

       
        System.out.println("Backward Traversal:");
        while (i.hasPrevious()) {
            int element = (int) i.previous(); 
            System.out.println("Previous element: " + element);
        }

       
        System.out.println("Final Contents of ArrayList:");
        for (Object element : al) { 
            System.out.println( element); 
        }
    }
}
