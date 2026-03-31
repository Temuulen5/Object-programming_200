package org.example.homework;

import java.util.Random;

public class Test {
    static void main() {
        Random random = new Random();
        for (int i = 0; i < 100; i++) {
            System.out.println(random.nextInt(-30, 31));
        }
    }
}
