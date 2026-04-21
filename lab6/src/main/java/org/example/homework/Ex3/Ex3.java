package org.example.homework.Ex3;

import java.util.HashSet;
import java.util.Scanner;

public class Ex3 {
    static void main() {
        Scanner input = new Scanner(System.in);

        HashSet<String> cfm100 = new HashSet<>();
        HashSet<String> csm202 = new HashSet<>();

        System.out.print("Програмчлалын үндэс (CFM100) хичээлийн оюутны тоо: ");
        int n1 = Integer.parseInt(input.nextLine());
        System.out.println("Оюутнуудын кодыг оруулна уу:");
        for (int i = 0; i < n1; i++) {
            cfm100.add(input.nextLine());
        }

        System.out.print("\nОбъект хандлагат (CSM202) хичээлийн оюутны тоо: ");
        int n2 = Integer.parseInt(input.nextLine());
        System.out.println("Оюутнуудын кодыг оруулна уу:");
        for (int i = 0; i < n2; i++) {
            csm202.add(input.nextLine());
        }

        HashSet<String> bothCourses = new HashSet<>(cfm100);
        bothCourses.retainAll(csm202);
        System.out.println("\n2. Хоёр хичээл үзэж буй оюутны тоо: " + bothCourses.size());

        HashSet<String> onlyCFM = new HashSet<>(cfm100);
        onlyCFM.removeAll(csm202);
        System.out.println("3. Програмчлалын үндэс үзсэн боловч ОХП үзээгүй оюутны тоо: " + onlyCFM.size());
        System.out.println("Оюутны кодууд: " + onlyCFM);

        HashSet<String> onlyCSM = new HashSet<>(csm202);
        onlyCSM.removeAll(cfm100);
        System.out.println("4. Програмчлалын үндэс үзээгүй боловч ОХП үзэж буй оюутны тоо: " + onlyCSM.size());
        System.out.println("Оюутны кодууд: " + onlyCSM);

        input.close();
    }
}
