package org.example;

public class LessonGrade {
    private String lessonCode;
    private String lessonName;
    private int year;
    private char semester;
    private int grade;

    public LessonGrade(String lessonCode, String lessonName, char semester, int grade) {
        this.lessonCode = lessonCode;
        this.lessonName = lessonName;
        this.year = 2025;
        this.semester = semester;
        this.grade = grade;
    }

    public String getLessonCode() {
        return lessonCode;
    }

    public String getLessonName() {
        return lessonName;
    }

    public int getYear() {
        return year;
    }

    public char getSemester() {
        return semester;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-15s | Жил: %d | Улирал: %c | Дүн: %d",
                lessonCode, lessonName, year, semester, grade);
    }
}
