package org.example.homework.Ex2;

import java.util.HashMap;
import java.util.Scanner;

public class Ex2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Double> gradePoints = new HashMap<>();
        gradePoints.put("A", 4.0);
        gradePoints.put("A-", 3.7);
        gradePoints.put("B+", 3.3);
        gradePoints.put("B", 3.0);
        gradePoints.put("B-", 2.7);
        gradePoints.put("C+", 2.3);
        gradePoints.put("C", 2.0);
        gradePoints.put("C-", 1.7);
        gradePoints.put("D+", 1.3);
        gradePoints.put("D", 1.0);
        gradePoints.put("F", 0.0);

        HashMap<String, String> grades = new HashMap<>();

        System.out.print("Хэдэн хичээлийн дүн оруулах вэ? ");
        int numCourses = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < numCourses; i++) {
            System.out.println((i + 1) + ". Хичээлийн код: ");
            String courseCode = sc.nextLine();
            System.out.println("Хичээлийн дүн: ");
            String grade = sc.nextLine().toUpperCase();

            grades.put(courseCode, grade);
        }

        double totalPoints = 0;
        int count = 0;

        for (String grade : grades.values()) {
            if (gradePoints.containsKey(grade)) {
                totalPoints += gradePoints.get(grade);
                count++;
            }
        }

        if (count > 0) {
            double gpa = totalPoints / count;
            System.out.println("Нийт хичээл: " + count);
            System.out.printf("Таны дундаж голч дүн: %.2f\n", gpa);
        } else {
            System.out.println("Дүн оруулаагүй байна.");
        }

        sc.close();
    }
}
