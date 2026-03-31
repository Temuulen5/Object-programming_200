package org.example;

public class Main {
    static void main() {
        Student st = new Student("001", "Temka");
        LibraryCard card1, card2;
        card1 = new LibraryCard(st);
        card2 = new LibraryCard();

        card1.setOwner(st);
        card2.setOwner(st);

        System.out.println("Card info 1");
        System.out.println(card1);

        System.out.println("Card info 2");
        System.out.println(card2);
    }
}
