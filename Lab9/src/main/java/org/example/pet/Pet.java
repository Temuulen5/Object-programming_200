package org.example.pet;

public class Pet {
    private String name;

    public String speak() {
        return name + " : I'm pet";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
