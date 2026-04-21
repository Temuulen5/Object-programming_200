public abstract class Student {
    private String name;
    protected int test[];
    protected String courseGrade;

    protected abstract void computeGrade();

    public Student(String name, int test[]) {
        this.name = name;
        this.test = test;
    }

    public String getCourseGrade() {
        return this.courseGrade;
    }

    public String getName() {
        return this.name;
    }
}
