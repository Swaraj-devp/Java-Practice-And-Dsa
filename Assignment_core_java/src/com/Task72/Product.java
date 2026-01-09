package com.Task72;

import java.util.Set;

public class Product {
    private String name;
    private int price;
    private int quantity;

    
    public Product(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

   
    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }

   
    public static boolean containsProduct(Set<Product> productSet, Product product) {
        for (Product p : productSet) {
            if (p.getName().equals(product.getName()) &&
                p.getPrice() == product.getPrice() &&
                p.getQuantity() == product.getQuantity()) {
                return true;
            }
        }
        return false;
    }
}

