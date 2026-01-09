package com.nt.Recursion;

public class Types {

    // 1. Direct Recursion
    void directRecursion(int n) {
        if (n > 0) {
            System.out.println("Direct: " + n);
            directRecursion(n - 1);
        }
    }

    // 2. Indirect Recursion (Mutual Recursion)
    void functionA(int n) {
        if (n > 0) {
            System.out.println("A: " + n);
            functionB(n - 1);
        }
    }

    void functionB(int n) {
        if (n > 0) {
            System.out.println("B: " + n);
            functionA(n - 2);
        }
    }

    // 3. Tail Recursion (Last operation before return)
    void tailRecursion(int n) {
        if (n > 0) {
            System.out.println("Tail: " + n);
            tailRecursion(n - 1);
        }
    }

    // 4. Head Recursion (Recursive call before any operation)
    void headRecursion(int n) {
        if (n > 0) {
            headRecursion(n - 1);
            System.out.println("Head: " + n);
        }
    }

    // 5. Tree Recursion (Function calls itself multiple times)
    void treeRecursion(int n) {
        if (n > 0) {
            System.out.println("Tree: " + n);
            treeRecursion(n - 1);
            treeRecursion(n - 2);
        }
    }

    // 6. Nested Recursion (Recursive call inside function argument)
    int nestedRecursion(int n) {
        if (n > 10) return n - 1;
        return nestedRecursion(nestedRecursion(n + 2));
    }

    // Main method to test different types of recursion
    public static void main(String[] args) {
        Types types = new Types();

        System.out.println("Direct Recursion:");
        types.directRecursion(5);

        System.out.println("\nIndirect Recursion:");
        types.functionA(5);

        System.out.println("\nTail Recursion:");
        types.tailRecursion(5);

        System.out.println("\nHead Recursion:");
        types.headRecursion(5);

        System.out.println("\nTree Recursion:");
        types.treeRecursion(5);

        System.out.println("\nNested Recursion:");
        System.out.println("Nested Result: " + types.nestedRecursion(5));
    }
}
