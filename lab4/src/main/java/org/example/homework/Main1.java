package org.example.homework;

import java.util.Scanner;

public class Main1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        double tempValue = scanner.nextDouble();
        //F
        Temperature temperature = new Temperature(tempValue);
        System.out.println(temperature);

        //F to C
        temperature.setCelsius();
        System.out.println(temperature);

        //C to F
        temperature.setFahrenheit();
        System.out.println(temperature);

        //F to F
        temperature.setFahrenheit();
        System.out.println(temperature);
    }
}
