package espe.edu.ec.schoolsimulator;

import espe.edu.ec.schoolsimulator.control.Operations;
import java.util.Scanner;

/**
 *
 * @author Julian Olalla, 404 Founders, @ESPE
 */
public class SchoolSimulator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Operations ops = new Operations();
        ops.loadJson();
        boolean bandera = true;

        while (bandera) {

            System.out.println("\n===== SISTEMA UNIVERSITARIO =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Registrar profesor");
            System.out.println("3. Crear curso");
            System.out.println("4. Inscribir estudiante en curso");
            System.out.println("5. Asignar profesor a curso");
            System.out.println("6. Mostrar estudiantes");
            System.out.println("7. Mostrar profesores");
            System.out.println("8. Mostrar cursos");
            System.out.println("9. Buscar estudiante por ID");
            System.out.println("10. Exportar CSV");
            System.out.println("0. Salir");

            int option;
            System.out.print("Seleccione una opción: ");
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número.");
                continue;
            }

            if (option == 1) {
                System.out.print("Ingrese el nombre: ");
                String name = scanner.nextLine();

                int age;
                System.out.print("Ingrese la edad: ");
                try {
                    age = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("La edad debe ser un número.");
                    continue;
                }

                System.out.print("Ingrese el ID: ");
                String studentId = scanner.nextLine();
                ops.addStudent(name, age, studentId);

            } else if (option == 2) {
                System.out.print("Ingrese el nombre: ");
                String name = scanner.nextLine();
                System.out.print("Ingrese el ID: ");
                String teacherId = scanner.nextLine();
                ops.addTeacher(name, teacherId);

            } else if (option == 3) {
                System.out.print("Ingrese el nombre del curso: ");
                String name = scanner.nextLine();
                ops.addCourse(name);

            } else if (option == 4) {
                System.out.print("ID del estudiante: ");
                String studentId = scanner.nextLine();
                System.out.print("Nombre del curso: ");
                String courseName = scanner.nextLine();
                ops.enrollStudent(studentId, courseName);

            } else if (option == 5) {
                System.out.print("ID del profesor: ");
                String teacherId = scanner.nextLine();
                System.out.print("Nombre del curso: ");
                String courseName = scanner.nextLine();
                ops.assignTeacher(teacherId, courseName);

            } else if (option == 6) {
                ops.showStudents();

            } else if (option == 7) {
                ops.showTeachers();

            } else if (option == 8) {
                ops.showCourses();

            } else if (option == 9) {
                System.out.print("Ingrese el ID del estudiante a buscar: ");
                String studentId = scanner.nextLine();
                ops.searchStudent(studentId);

            } else if (option == 10) {
                ops.exportCsv();

            } else if (option == 0) {
                bandera = false;
                System.out.println("Saliendo del sistema...");

            } else {
                System.out.println("Opción inválida.");
            }
        }
    }
}
