package org.example.school;

import java.util.ArrayList;
import java.util.List;

public class School {
    static void main() {
        Student st1 = new Student("Bold", new int[]{70, 40, 50});
        GraduateStudent st2 = new GraduateStudent("Bold", new int[]{70, 40, 50});
        UnderGraduateStudent st3 = new UnderGraduateStudent("Bold", new int[]{70, 40, 50});

        st2.computeGrade();
        st3.computeGrade();

        List<Student> students = new ArrayList<>();
        students.add(st1);
        students.add(st2);
        students.add(st3);

        for (Student s : students) {
            System.out.println(s.getCourseGrade());
        }
    }
}
