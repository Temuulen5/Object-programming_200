package org.example.homework.library;

public class Student {
    private String code;
    private String name;
    private static final String PREFIX = "B";

    public Student(String code, String name) {
        this.code = PREFIX + code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student {" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
