package com.nt.polymorphism;

public class MethodOverloadingDemo {

    public int add(int a, int b) {
        return a + b;
    }

    public float add(float a, float b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public long add(long a, long b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        MethodOverloadingDemo m = new MethodOverloadingDemo();

        // Calling the 'add' method and printing the result for each case
        System.out.println("Addition of two integers: " + m.add(10, 20));
        System.out.println("Addition of two doubles: " + m.add(10.5, 11.5));
        System.out.println("Addition of two float numbers: " + m.add(10.10f, 11.0f));
        System.out.println("Addition of two long numbers: " + m.add(10000000000L, 20000000000L));
        System.out.println("Addition of three integers: " + m.add(10, 20, 30));
    }
}
