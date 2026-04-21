package org.example.pet;

public class Main {
    static void main() {
        Pet p = new Pet();
        p.setName("PP");
        System.out.println(p.speak());


        Cat kitty = new Cat();
        kitty.setName("Kitty");
        Dog max = new Dog();
        max.setName("Max");

        System.out.println(kitty.speak());
        System.out.println(max.speak());

        Pet pet = new Dog();
        pet.setName("my babe");
        System.out.println(pet.speak());

//        Cat k = new Pet();
//        Dog d = new Cat();
        Pet pp = new Cat();
    }
}
