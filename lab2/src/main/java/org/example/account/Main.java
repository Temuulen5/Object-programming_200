package org.example.account;

public class Main {
    static void main() {
        Account acct;
        acct = new Account();
        acct.setInitialBalance(250);
        acct.add(20);

        System.out.println("Balance: " + acct.getCurrentBalance());

        Account acc1 = new Account("John Doe",300);
        Account acc2 = new Account("John Doe",500);

        System.out.println(acc1.getCurrentBalance());
        System.out.println(acc2.getCurrentBalance());

        //6. Class A bolon C
        //7. Anhnii utga onooh
        //8.  this.score = val;
    }
}
