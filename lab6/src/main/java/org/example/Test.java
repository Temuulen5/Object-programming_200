package org.example;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Test {
    static void main() {
        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter age: ");
//        int age = scanner.nextInt();  //
//        System.out.println("Age: " + age);

        try {
            System.out.print("Enter age: ");
            int age = scanner.nextInt();
            System.out.println("Age: " + age);
        } catch (InputMismatchException e) {
            scanner.next();
            System.out.println("Invalid input! Please enter a number.");
        }

        System.out.println("Enter age†");
        int age = scanner.nextInt();
        System.out.println(age);

//        int age = 0;
//        boolean validInput = false;
//
//        while (!validInput) {
//            try {
//                System.out.print("Enter age: ");
//                age = scanner.nextInt();
//                validInput = true;
//            } catch (InputMismatchException e) {
//                System.out.println("Invalid input! Please enter a number.");
//                scanner.next();
//            }
//        }
//        System.out.println("Age: " + age);
    }
}
