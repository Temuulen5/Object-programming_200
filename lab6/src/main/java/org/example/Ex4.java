package org.example;

import java.util.HashSet;
import java.util.Set;

public class Ex4 {
    static void main() {
        Set<Fraction> st = new HashSet<>();
        st.add(new Fraction(1, 2));
        st.add(new Fraction(2, 3));
        st.add(new Fraction(3, 4));
        System.out.println("size = " + st.size());
        Fraction aa = new Fraction(1, 2);
        Fraction bb = new Fraction(1, 2);

        if (aa.equals(bb)) System.out.println("equal");
        else System.out.println("not equal");

        if (aa == bb) System.out.println("==");
        else System.out.println("not ==");

        if (st.contains(aa)) System.out.println("contains");
        else System.out.println("not contain");
    }
}
