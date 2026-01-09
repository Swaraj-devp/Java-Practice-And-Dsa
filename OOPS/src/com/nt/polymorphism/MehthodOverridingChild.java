package com.nt.polymorphism;

public class MehthodOverridingChild extends MethodOverridingParent{

	
	 @Override
	    public void takeBike() {
	        super.takeBike();  // Parent's suggestion (Shine bike)
	        System.out.println("Child: No, let's take a Bullet bike instead!");
	    }

	    public static void main(String[] args) {
	        // Creating a child object to call the overridden method
	    	MehthodOverridingChild child = new MehthodOverridingChild();
	        child.takeBike();  // Calling the overridden method
	    }
	}