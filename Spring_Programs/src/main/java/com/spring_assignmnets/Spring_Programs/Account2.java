package com.spring_assignmnets.Spring_Programs;

public class Account2 {
    private String number;
    private String holder;
    private double balance;
    private String type;

    // Setters
    public void setNumber(String number) {
        this.number = number;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Method to display details
    public void display() {
        System.out.println("Account Number: " + number);
        System.out.println("Account Holder: " + holder);
        System.out.println("Balance: " + balance);
        System.out.println("Account Type: " + type);
    }
}
