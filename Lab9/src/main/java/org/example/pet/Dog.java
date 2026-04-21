package org.example.pet;

public class Dog extends Pet {
    @Override
    public String speak() {
        return super.speak() + " Woof woof";
    }
}
