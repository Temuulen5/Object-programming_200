package org.example.homework.height;

public class Main {
    static void main() {
        Height height = new Height();
        height.setAge(18);
        height.setHeight(184);
        System.out.println(height.getRecommendedHeight());
    }
}
