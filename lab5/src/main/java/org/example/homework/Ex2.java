package org.example.homework;
import java.util.Arrays;

public class Ex2 {
    static PersonInfo[] people = new PersonInfo[5];

    static void main() {
        //1
        people[0] = new PersonInfo("Bataa", "Dorj", "bataa@gmail.com");
        people[0].addPhoneNumber("1111111");
        people[0].addPhoneNumber("1212121");

        people[1] = new PersonInfo("Suren", "Dolgor", "suren@gmail.com");
        people[1].addPhoneNumber("22222222");
        people[1].addPhoneNumber("23232323");

        people[2] = new PersonInfo("Huslen", "Anar", "huslen5@gmail.com");
        people[2].addPhoneNumber("33333333");
        people[2].addPhoneNumber("34343434");

        people[3] = new PersonInfo("Enhrii", "Togtoh", "enhrii_8@gmail.com");
        people[3].addPhoneNumber("4444444");
        people[3].addPhoneNumber("91919191");

        people[4] = new PersonInfo("Hulan", "Bat", "hulan7@gmail.com");
        people[4].addPhoneNumber("5555555");
        people[4].addPhoneNumber("6666666");
        people[4].addPhoneNumber("7777777");
        people[4].addPhoneNumber("8888888");

        String[] testNumbers = getNumberByName("Hulan");
        if (testNumbers != null) {
            for (String n : testNumbers) {
                System.out.println("\t" + n);
            }
        }

        String testMail = getMailByName("Enhrii");
        System.out.println("\t" + testMail);
        printNameByNumber("91919191");

        //5
        people[0] = null;
        System.out.println(Arrays.toString(people));
    }

    //2
    static String[] getNumberByName(String name) {
        for (PersonInfo p : people) {
            if (p.getFirstName().equals(name)) {
                return p.getPhoneNumber();
            }
        }
        return null;
    }

    //3
    static String getMailByName(String name) {
        for (PersonInfo p : people) {
            if (p.getFirstName().equals(name)) {
                return p.getMail();
            }
        }
        return null;
    }

    //4
    static void printNameByNumber(String num) {
        for (PersonInfo p : people) {
            for (int i = 0; i < p.getPhoneNumber().length; i++) {
                if (num.equals(p.getPhoneNumber()[i])) {
                    System.out.printf("Owner of %s number is %s\n", num, p.getFirstName());
                }
            }
        }
    }
}
