package org.example;

public class BankLoanSystem {
    static void main() {
        LoanAccount loanAccount = new LoanAccount("1825179348",
                "Temuulen",
                500,
                "usd",
                5.2f);

        System.out.println(loanAccount);

        loanAccount.debitTransaction(200);
        System.out.println(loanAccount);

        loanAccount.creditTransaction(300);
        System.out.println(loanAccount);

        loanAccount.creditTransaction(500);
        System.out.println(loanAccount);
    }
}
