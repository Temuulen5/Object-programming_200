package org.example.homework.Ex1;

public class Main {
    static PersonInfo[] people = new PersonInfo[5];

    static void main() {
        PersonInfo p1 = new PersonInfo("Dulam", "dulam@gmail.com", "99145567");
        PersonInfo p2 = new PersonInfo("Enhrii", "enhrii@gmail.com", "91911919");
        PersonInfo p3 = new PersonInfo("Hurel", "hurel7@gmail.com", "89891551");


        people[0] = p1;
        people[1] = p2;
        people[2] = p3;

        System.out.println(getNumberByName("Dulam"));
        System.out.println(getMailByName("Hurel"));
        printNameByNumber("91911919");
        deleteByName("Hurel");

        for (PersonInfo p : people) {
            System.out.println(p);
        }
    }

    private static String getNumberByName(String input) {
        for (PersonInfo p : people) {
            if (p.getName().equals(input)) {
                return p.getPhoneNumber();
            }
        }
        return "Нэр олдсонгүй";
    }

    private static String getMailByName(String input) {
        for (PersonInfo p : people) {
            if (p.getName().equals(input)) {
                return p.getEmail();
            }
        }
        return "Нэр олдсонгүй";
    }

    private static void printNameByNumber(String input) {
        for (PersonInfo p : people) {
            if (p != null && p.getPhoneNumber().equals(input)) {
                System.out.println(p.getName());
            }
        }
    }

    private static void deleteByName(String input) {
        for (int i = 0; i < 3; i++) {
            if (people[i].getName().equals(input)) {
                people[i] = null;
            }
        }
    }
}
