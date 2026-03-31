package org.example;

public class LoanAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private Currency currency;
    private float loanRate;

    public LoanAccount(String accountNumber, String ownerName, double balance, String currency, float loanRate) {
        this.accountNumber = "MN" + accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.currency = Currency.valueOf(currency.toUpperCase());
        this.loanRate = loanRate;
    }

    public void debitTransaction(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Зээл амжилттай");
        } else {
            System.out.println("Боломжгүй дүн байна.");
        }
    }

    public void creditTransaction(double amount) {
        if (amount > 0) {
            double preCalculation = this.balance - amount;
            if (preCalculation > 0) {
                this.balance = preCalculation;
                System.out.println("Гүйлгээ амжилттай");
            } else {
                System.out.println("Дансны үлдэгдэл хүрэлцэхгүй байна");
            }
        } else {
            System.out.println("Боломжгүй дүн байна");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public Currency getCurrency() {
        return currency;
    }

    public float getLoanRate() {
        return loanRate;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "LoanAccount information: " +
                "\n accountNumber = " + accountNumber +
                "\n ownerName = " + ownerName +
                "\n balance = " + balance +
                "\n currency = " + currency +
                "\n loanRate = " + loanRate;
    }
}
