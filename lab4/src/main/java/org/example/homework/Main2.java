package org.example.homework;

import java.util.Scanner;

public class Main2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Circle outerCircle = new Circle(scanner.nextDouble());
        Circle innerCircle = new Circle(scanner.nextDouble());
        double result = outerCircle.getArea() - innerCircle.getArea();
        System.out.println(result);
    }
}
