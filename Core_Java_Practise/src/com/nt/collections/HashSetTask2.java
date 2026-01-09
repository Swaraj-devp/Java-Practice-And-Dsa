package com.nt.collections;

import java.util.HashSet;

public class HashSetTask2 {

    public static void main(String[] args) {
        // Create a HashSet of Employee objects
        HashSet<Employee> employeeSet = new HashSet<>();

        // Add Employee objects to the HashSet
        employeeSet.add(new Employee(101, "sam", 10000));
        employeeSet.add(new Employee(102, "sameer", 2000));
        employeeSet.add(new Employee(103, "shyam", 30000));
        employeeSet.add(new Employee(104, "ram", 4000));
        employeeSet.add(new Employee(105, "ramesh", 15000));
        employeeSet.add(new Employee(101, "sam", 10000)); 

        // Display the HashSet
        System.out.println("Employees in HashSet: " + employeeSet);
    }
}
