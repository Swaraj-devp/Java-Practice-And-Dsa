package com.nt.Basics;

import java.util.Scanner; 

public class UserInput {   

    public static void main(String[] args) {
        
       
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your name: ");
        String name = sc.nextLine();  

        //sc.nectInt()
        //sc.nextFloat().
       //sc.nextDouble()
        //sc.nextLong()  etc....
        System.out.println("Your name is: " + name);  
        
        sc.close(); 
    }
}
