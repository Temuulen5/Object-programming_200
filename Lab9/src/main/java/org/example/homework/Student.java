package org.example.homework;

public class Student {
    private String name;
    protected int test[];
    protected String courseGrade;

    public Student(String name, int test[]) {
        this.name = name;
        this.test = test;
    }

    protected double getAverage() {
        double sum = 0;
        for (int i = 0; i < test.length; i++) {
            sum += test[i];
        }
        return sum / test.length;
    }

    public String getCourseGrade() {
        return this.courseGrade;
    }

    public String getName() {
        return this.name;
    }
}
