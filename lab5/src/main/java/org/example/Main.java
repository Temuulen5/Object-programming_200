package org.example;

import java.util.Scanner;
import java.util.stream.StreamSupport;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String[] monthName = {
                "January", "February", "March", "April",
                "May", "June", "July", "August",
                "September", "October", "November", "December"
        };

        double[] rainfall = new double[12];
        double seasonAvg[] = new double[rainfall.length / 3];

        double sum = 0.0;
        for (int i = 0; i < rainfall.length; i++) {
            System.out.print(monthName[i] + " : ");
            sum += rainfall[i] = scanner.nextDouble();
        }

        System.out.println("annual avg = " + sum / rainfall.length);

        sum = 0;

        for (int i = 0; i < rainfall.length; i++) {
            if (i % 3 == 0) {
                sum = 0;
            }
            sum += rainfall[i];
            if (i % 3 == 2) {
                int seasonIndex = i / 3;
                seasonAvg[seasonIndex] = sum / 3;
            }
        }

        for (int i = 0; i < seasonAvg.length; i++) {
            System.out.println("" + (i + 1) + "-r uliral = " + seasonAvg[i]);
        }
    }
}
