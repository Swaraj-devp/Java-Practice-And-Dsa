package com.nt.Array;

public class Person {
    // Public variables
    public String name;
    public int age;

    // Public method to set details
    public void setDetails(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Public method to display details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Main method in the same class
    public static void main(String[] args) {
        Person person = new Person();
        person.setDetails("Swaraj", 21); // Setting values using public method
        person.displayDetails(); // Displaying values using public method
    }
}
