package org.example.account;

public class Account {
    private double balance;
    private String name;

    public Account(String name, double balance) {
        this.balance = balance;
        this.name = name;
    }

    public Account() {
    }

    public void add(double value) {
        if (value > 0)
            balance += value;
    }

    public double getCurrentBalance() {
        return this.balance;
    }

    public void setInitialBalance(double value) {
        if (value > 0)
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
