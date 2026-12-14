package espe.edu.ec.schoolsimulator.control;

import java.util.ArrayList;

/**
 *
 * @author Julian Olalla, 404 Founders, @ESPE
 */
public class Teacher {
    
    public String name;
    public String teacherId;
    public ArrayList<Course> courses;

    public Teacher(String name, String teacherId) {
        this.name = name;
        this.teacherId = teacherId;
        this.courses = new ArrayList<>();
    }

    public void assignCourse(Course course) {
        course.teacher = this;
        this.courses.add(course);
    }

    public void showInformation() {
        System.out.println("Nombre: " + name);
        System.out.println("ID: " + teacherId);
        showCourses();
    }

    public void showCourses() {
        System.out.println("Cursos:");

        for (Course course : courses) {
            System.out.println("- " + course.name);
        }
    }
}
