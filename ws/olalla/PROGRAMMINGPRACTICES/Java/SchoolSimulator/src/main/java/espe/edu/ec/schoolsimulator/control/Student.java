package espe.edu.ec.schoolsimulator.control;

import java.util.ArrayList;

/**
 *
 * @author Julian Olalla, 404 Founders, @ESPE
 */
public class Student {
    
     public String name;
    public int age;
    public String studentId;
    public ArrayList<Course> courses;

    public Student(String name, int age, String studentId) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.courses = new ArrayList<>();
    }

    public void enrollCourse(Course course) {
        course.addStudents(this);
        this.courses.add(course);
    }

    public void showInformation() {
        System.out.println("Nombre: " + name);
        System.out.println("Edad: " + age);
        System.out.println("ID: " + studentId);
        showCourses();
    }

    public void showCourses() {
        System.out.println("Cursos:");

        for (Course course : courses) {
            System.out.println("- " + course.name);
        }
    }
}
