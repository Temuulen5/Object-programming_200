package org.example.school;

public class GraduateStudent extends Student {
    public GraduateStudent(String name, int[] test) {
        super(name, test);
    }

    public void computeGrade() {
        int s = 0;
        for (int i = 0; i < test.length; i++) {
            s += test[i];
        }
        if (s / test.length >= 80)
            courseGrade = "Pass";
        else courseGrade = "No pass";
    }
}
