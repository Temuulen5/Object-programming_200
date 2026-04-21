package org.example.school;

public class UnderGraduateStudent extends Student {

    public UnderGraduateStudent(String name, int[] test) {
        super(name, test);
    }

    public void computeGrade() {
        int s = 0;
        for (int i = 0; i < test.length; i++) {
            s += test[i];
        }
        if (s / test.length >= 70)
            courseGrade = "Pass";
        else courseGrade = "No pass";
    }
}
