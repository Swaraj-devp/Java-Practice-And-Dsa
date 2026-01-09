package com.nt.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(40);
        al.add(55);
        al.add(45);
        al.add(20);
        al.add(30);
        
        // Removing the element '20'
        Iterator<Integer> i = al.iterator();
        while (i.hasNext()) {
            int a = i.next();
            if (a == 20 || a==40) {
                i.remove();
            }
        }
        
        // Printing the elements in the ArrayList
        System.out.println("Contents of ArrayList after removal:");
        for (int element : al) {
            System.out.println(element);
        }
    }
}
