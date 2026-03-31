package org.example;

public class LibraryCard {
    private Student owner;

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

    @Override
    public String toString() {
        return "card: " + owner.toString();
    }
}
