package org.example.homework;

public class School {
    static void main() {
        BachelorStudent st1 = new BachelorStudent("Bold", new int[]{70, 90, 80});
        MasterStudent st2 = new MasterStudent("Bold", new int[]{80, 60, 50});
        DoctorStudent st3 = new DoctorStudent("Saraa", new int[]{88, 99, 90});

        st1.computeGrade();
        st2.computeGrade();
        st3.computeGrade();

        System.out.println(st1.getCourseGrade());
        System.out.println(st2.getCourseGrade());
        System.out.println(st3.getCourseGrade());
    }
}
