package org.example.homework;

public class MasterStudent extends Student{
    public MasterStudent(String name, int[] test) {
        super(name, test);
    }
    public void computeGrade() {
        if (super.getAverage() >= 84)
            courseGrade = "Pass";
        else courseGrade = "No pass";
    }
}
