package org.example.homework;

public class Q3Main {
    static void main() {
        QuestionThree q3;
        q3 = new QuestionThree();
        q3.init();
        q3.count = q3.increment() + q3.increment();
        System.out.println(q3.increment());
    }
}
