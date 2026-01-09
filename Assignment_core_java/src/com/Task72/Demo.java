package com.Task72;
import java.util.LinkedHashSet;
import java.util.Set;

public class Demo {

	/*
	 * 72. class Product{ String name; Int price; Int quantity; //do required
	 * changes in Product class } Now create HashSet of Product and make sure
	 * duplicates are not there
	 * 
	 * 
	 */
	
    public static void addProductIfNotDuplicate(Set<Product> productSet, Product product) {
        if (!Product.containsProduct(productSet, product)) {
            productSet.add(product);
        }
    }

    public static void main(String[] args) {
        Set<Product> productSet = new LinkedHashSet<>();

      
        Product p1 = new Product("laptop", 10000, 10);
        Product p2 = new Product("phone", 15000, 20);
        Product p3 = new Product("camera", 10000, 10); 

       
        addProductIfNotDuplicate(productSet, p1);
        addProductIfNotDuplicate(productSet, p2);
        addProductIfNotDuplicate(productSet, p3);

       
        for (Product product : productSet) {
            System.out.println(product);
        }
    }
}
