package espe.edu.ec.schoolsimulator.control;

import java.util.ArrayList;
/**
 *
 * @author Julian Olalla, 404 Founders, @ESPE
 */
public class Course {
    public String name;
    public ArrayList<Student> students;
    public Teacher teacher;

    public Course(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.teacher = null;
    }

    public void addStudents(Student student) {
        this.students.add(student);
    }

    public void showInformation() {
        System.out.println("Curso: " + name);
        showTeacher();
        showStudents();
    }

    public void showStudents() {
        System.out.println("Estudiantes:");

        for (Student student : students) {
            System.out.println("- " + student.name);
        }
    }

    public void showTeacher() {
        if (teacher != null) {
            System.out.println("Profesor: " + teacher.name);
        } else {
            System.out.println("Profesor: sin asignar");
        }
    }
}
