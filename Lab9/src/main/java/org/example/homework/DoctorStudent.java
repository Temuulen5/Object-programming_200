package org.example.homework;

public class DoctorStudent extends Student {
    public DoctorStudent(String name, int[] test) {
        super(name, test);
    }

    public void computeGrade() {
        if (super.getAverage() >= 90)
            courseGrade = "Pass";
        else courseGrade = "No pass";
    }
}
