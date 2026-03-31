package org.example.homework;

public class Account {
    private double balance;
    private String name;
    private static final double MIN_BALANCE = 50;
    private static final double MAX_BALANCE = 5000000;

    public Account(String name, double balance) {
        this.balance = balance;
        this.name = name;
    }

    public Account() {
    }

    public void add(double value) {
        if (value > 0 && value + this.balance <= MAX_BALANCE)
            balance += value;
        else
            System.out.println("Таны оруулсан дүн хэтэрхий их байна.");
    }

    public void reduce(double value) {
        double preCalculation = this.balance - value;
        if (preCalculation > MIN_BALANCE && value > 0)
            this.balance = preCalculation;
        else
            System.out.println("Үлдэгдэл хүрэлцэхгүй байна.");
    }

    public double getCurrentBalance() {
        return this.balance;
    }

    public void setInitialBalance(double value) {
        if (value > MIN_BALANCE && value < MAX_BALANCE)
            balance = value;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
