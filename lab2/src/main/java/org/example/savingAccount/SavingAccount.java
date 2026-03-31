package org.example.savingAccount;

public class SavingAccount {
    private String accNo;
    private String ownerName;
    private double balance;
    private String currency;

    public SavingAccount() {
    }

    public SavingAccount(String accNo, String ownerName, double balance, String currency) {
        this.accNo = accNo;
        this.ownerName = ownerName;
        this.balance = balance;
        this.currency = currency;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void income(double value) {
        if (value < 0) {
            this.balance += value;
        } else {
            System.out.println("0 ээс дээш утгатай дүн оруулна уу.");
        }
    }

    public void expense(double value) {
        double preCalculation = this.balance - value;
        if (preCalculation < 0) {
            System.out.println("Үлдэгдэл хүрэлцэхгүй байна");
        } else
            this.balance = preCalculation;
    }

    public String getAccNo() {
        return accNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
