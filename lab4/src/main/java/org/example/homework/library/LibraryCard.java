package org.example.homework.library;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class LibraryCard {
    private Student owner;
    private GregorianCalendar expire_date;

    public LibraryCard() {
        System.out.println("Construction 1");
        this.owner = null;
    }

    public LibraryCard(Student owner) {
        System.out.println("Construction 1");
        this.owner = owner;
    }

    public Student getOwner() {
        return owner;
    }

    public void setOwner(Student owner) {
        this.owner = owner;
    }

    public void setExpDate(GregorianCalendar date) {
        this.expire_date = date;
    }

    public int getExpYear() {
        return expire_date.get(Calendar.YEAR);
    }

    public int getExpMonth() {
        return expire_date.get(Calendar.MONTH);
    }

    public int getExpDay() {
        return expire_date.get(Calendar.DATE);
    }

    @Override
    public String toString() {
        return "card: " + owner.toString() +
                "\nexpiration date: " + expire_date;
    }
}
