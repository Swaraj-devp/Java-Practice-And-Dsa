package com.nt.collections;

import java.util.HashSet;
import java.util.Set;

public class HashSetProductDemo {

    public static void main(String[] args) {
       
        Set<Product1> productSet = new HashSet<>();

       
        productSet.add(new Product1("Laptop", 1000, 10));
        productSet.add(new Product1("Smartphone", 500, 20));
        productSet.add(new Product1("Headphones", 100, 30));
        productSet.add(new Product1("Laptop", 1000, 10)); 
        productSet.add(new Product1("mobile", 1000, 10)); 

       
        System.out.println("Products in HashSet (with duplicates removed):");
        for (Product1 product : productSet) {
            System.out.println(product);
        }
    }
    
}
