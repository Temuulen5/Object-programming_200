package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Register {
    static void main() {
        Map<String, Integer> map = new HashMap<>();
        System.out.println("""
                Хэрэглэх заавар 😉
                0. Гарах
                1. Бүх хүнийг харах
                2. Хүн нэмэх
                3. Хүн хасах
                """);
        Scanner scanner = new Scanner(System.in);
        String[] input = scanner.nextLine().split("\\s+");

        while (!input[0].equals("0")) {
            switch (input[0]) {

                case "1":
                    int counter = 0;
                    if (map.isEmpty())
                        System.out.println("Хүн алга 🤷‍♂️.");
                    else {
                        for (String name : map.keySet()) {
                            System.out.printf("%d. %s\n", ++counter, name);
                        }
                    }
                    break;

                case "2":
                    System.out.println("Нэмэх хүний нэр, насыг зайгаар тусгаарлаж оруулна уу.");
                    String[] newPerson = scanner.nextLine().split("\\s+");
                    int age = Integer.parseInt(newPerson[1]);
                    if (age >= 130 || age < 0)
                        System.out.println("Тийм настай хүн байдгүшдээ 🤓☝️.");
                    else {
                        map.put(newPerson[0], age);
                        System.out.println("Амжилттай нэмлээ 😁 .");
                    }
                    break;

                case "3":
                    if (map.isEmpty())
                        System.out.println("Хүн алга 🤷‍♂️.");
                    else {
                        System.out.println("Хасах хүний нэр болон насыг оруулна уу.");
                        String[] identity = scanner.nextLine().split("\\s+");
                        String name = identity[0];

                        Integer removed = map.remove(name);
                        if (removed != null)
                            System.out.println("Амжилттай устгалаа.");
                        else
                            System.out.println("Тийм хүн олдсонгүй дээ хө 😅.");
                    }
            }
            input = scanner.nextLine().split("\\s+");
        }
    }
}
