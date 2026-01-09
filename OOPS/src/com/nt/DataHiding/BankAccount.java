package com.nt.DataHiding;

public class BankAccount {
    private double balance; // Private variable (hidden from direct access)

   

    public BankAccount(double balance) {
		this.balance = balance;
	}

	// Public method to get balance (controlled access)
    public double getBalance() {
        return balance;
    }

    // Public method to deposit money (controlled modification)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public static void main(String[] args) {
    	BankAccount account = new BankAccount(5000);

        // Cannot access balance directly (data hiding)
        // System.out.println(account.balance); // ❌ Error: balance has private access

        // Accessing balance using getter method
        System.out.println("Balance: " + account.getBalance());

        // Depositing money using method (controlled access)
        account.deposit(2);
        System.out.println("Updated Balance: " + account.getBalance());
    }
}
