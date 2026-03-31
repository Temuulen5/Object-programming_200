package org.example;

public class Ex2 {
    static void main() {
        Fraction[] frs = new Fraction[3];
        Fraction fr1 = new Fraction(1, 2);
        Fraction fr2 = new Fraction(2, 3);
        Fraction fr3 = new Fraction(3, 4);
        frs[0] = fr1;
        frs[1] = fr2;
        frs[2] = fr3;

        for (Fraction frac : frs) {
            System.out.println(frac);
        }
        Fraction sum = frs[0];
        for (int i = 0; i < frs.length; i++) {
            sum = sum.add(frs[i]);
        }
        System.out.println(sum);
        frs[1] = frs[2];
        for (Fraction frac : frs) {
            System.out.println(frac);
        }
        int idx = searchDenomi(frs, 4);
        System.out.println(idx);
    }

    private static int searchDenomi(Fraction[] fracs, int denomi) {
        for (int i = 0; i < fracs.length; i++) {
            if (fracs[i] != null && fracs[i].getDenomi() == denomi) {
                return i;
            }
        }
        return -1;
    }

}
