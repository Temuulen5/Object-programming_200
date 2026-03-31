package org.example;

import java.util.LinkedList;
import java.util.List;

public class Ex2 {
    static void main() {
        List<Fraction> fractions = new LinkedList<>();
        fractions.add(new Fraction(1, 2));
        fractions.add(new Fraction(2, 3));
        fractions.add(new Fraction(3, 4));

        for (Fraction fr : fractions) {
            System.out.println(fr);
        }

        Fraction sum = new Fraction(0, 1);

        for (Fraction fr : fractions) {
            sum = sum.add(fr);
        }

        System.out.println("sum = " + sum);
        fractions.remove(1);
        System.out.println("size is " + fractions.size());
    }
}
