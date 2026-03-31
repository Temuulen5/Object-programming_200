package org.example.homework.height;

public class Height {
    private int age;
    private double height;

    public Height(int age, double height) {
        this.age = age;
        this.height = height;
    }

    public Height() {
    }

    public double getRecommendedHeight() {
        return (height - 100 + (double) age / 10) * 0.90;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return "Height{" +
                "age=" + age +
                ", height=" + height +
                '}';
    }
}
