package org.example.homework.library;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Main {
    static void main() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2030, Calendar.APRIL, 3);
        LibraryCard libraryCard = new LibraryCard();
        Student student = new Student("241960047", "Temuulen");

        libraryCard.setOwner(student);
        libraryCard.setExpDate(gregorianCalendar);

        System.out.println(libraryCard.getExpYear());
        System.out.println(libraryCard.getExpMonth());
        System.out.println(libraryCard.getExpDay());
    }
}
