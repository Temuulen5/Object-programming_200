package org.example.homework;

public class BachelorStudent extends Student {
    public BachelorStudent(String name, int[] test) {
        super(name, test);
    }

    public void computeGrade() {
        if (super.getAverage() >= 74)
            courseGrade = "Pass";
        else courseGrade = "No pass";
    }
}
