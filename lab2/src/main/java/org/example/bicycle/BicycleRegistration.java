package org.example.bicycle;

public class BicycleRegistration {
    public static void main() {
        Bicycle bike1;
        bike1 = new Bicycle();

        bike1.setOwnerName("Temuulen");

        String name = bike1.getOwnerName();

        System.out.println(name);
        System.out.println(bike1);
    }
}

