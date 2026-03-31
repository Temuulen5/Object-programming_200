package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Ex1 {
    static void main() {
        List<Double> rfs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("n = ");
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            double val = scanner.nextDouble();
            rfs.add(val);
        }

        for (double value : rfs) {
            System.out.println(value);
        }

        System.out.println("1 - r index value = " + rfs.get(1));
        rfs.remove(2);
        Iterator<Double> itr = rfs.iterator();

        while (itr.hasNext()) {
            double val = itr.next();
            System.out.println(val);
        }

        for (double value : rfs) {
            System.out.println(value);
        }

        System.out.println("size is " + rfs.size());
        rfs.clear();
        System.out.println("size is " + rfs.size());
    }
}
