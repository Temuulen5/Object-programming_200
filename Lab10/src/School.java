import java.util.ArrayList;
import java.util.List;

public class School {
    static void main() {
        Student[] array = new Student[2];
        array[0] = new GraduateStudent("Bold", new int[]{70, 40, 50});
        array[1] = new UnderGraduateStudent("Dorj", new int[]{70, 80, 90});

        for (int i = 0; i < array.length; i++) {
            array[i].computeGrade();
            System.out.println(array[i].getCourseGrade());
        }

        List<Student> students = new ArrayList<>();
        students.add(new UnderGraduateStudent("Bold", new int[]{70, 40, 50}));
        students.add(new GraduateStudent("Dorj", new int[]{70, 80, 90}));

        for (Student s : students) {
            s.computeGrade();
            System.out.println(s.getCourseGrade());
        }
    }
}
