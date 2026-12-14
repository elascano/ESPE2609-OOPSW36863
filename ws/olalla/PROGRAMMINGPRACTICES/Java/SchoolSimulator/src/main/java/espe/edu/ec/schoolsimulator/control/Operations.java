package espe.edu.ec.schoolsimulator.control;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class Operations {

    public ArrayList<Student> students;
    public ArrayList<Teacher> teachers;
    public ArrayList<Course> courses;

    public Operations() {
        this.students = new ArrayList<>();
        this.teachers = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // ---------- Buscar ----------

    public Student findStudent(String studentId) {
        for (Student student : students) {
            if (student.studentId.equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    public Teacher findTeacher(String teacherId) {
        for (Teacher teacher : teachers) {
            if (teacher.teacherId.equals(teacherId)) {
                return teacher;
            }
        }
        return null;
    }

    public Course findCourse(String name) {
        for (Course course : courses) {
            if (course.name.equalsIgnoreCase(name)) {
                return course;
            }
        }
        return null;
    }

    // ---------- Registrar ----------

    public void addStudent(String name, int age, String studentId) {
        if (findStudent(studentId) != null) {
            System.out.println("Ya existe un estudiante con ese ID.");
            return;
        }

        students.add(new Student(name, age, studentId));
        saveJson();
        System.out.println("Estudiante registrado correctamente.");
    }

    public void addTeacher(String name, String teacherId) {
        if (findTeacher(teacherId) != null) {
            System.out.println("Ya existe un profesor con ese ID.");
            return;
        }

        teachers.add(new Teacher(name, teacherId));
        saveJson();
        System.out.println("Profesor registrado correctamente.");
    }

    public void addCourse(String name) {
        if (findCourse(name) != null) {
            System.out.println("Ya existe un curso con ese nombre.");
            return;
        }

        courses.add(new Course(name));
        saveJson();
        System.out.println("Curso creado correctamente.");
    }

    // ---------- Relacionar ----------

    public void enrollStudent(String studentId, String courseName) {
        Student student = findStudent(studentId);
        Course course = findCourse(courseName);

        if (student == null) {
            System.out.println("Estudiante no encontrado.");
        } else if (course == null) {
            System.out.println("Curso no encontrado.");
        } else if (student.courses.contains(course)) {
            System.out.println("El estudiante ya está en ese curso.");
        } else {
            student.enrollCourse(course);
            saveJson();
            System.out.println("Estudiante inscrito correctamente.");
        }
    }

    public void assignTeacher(String teacherId, String courseName) {
        Teacher teacher = findTeacher(teacherId);
        Course course = findCourse(courseName);

        if (teacher == null) {
            System.out.println("Profesor no encontrado.");
        } else if (course == null) {
            System.out.println("Curso no encontrado.");
        } else {
            // si el curso ya tenía profesor, se le quita el curso
            if (course.teacher != null) {
                course.teacher.courses.remove(course);
            }

            teacher.assignCourse(course);
            saveJson();
            System.out.println("Profesor asignado correctamente.");
        }
    }

    // ---------- Mostrar ----------

    public void showStudents() {
        for (Student student : students) {
            student.showInformation();
            System.out.println("--------------------");
        }
    }

    public void showTeachers() {
        for (Teacher teacher : teachers) {
            teacher.showInformation();
            System.out.println("--------------------");
        }
    }

    public void showCourses() {
        for (Course course : courses) {
            course.showInformation();
            System.out.println("--------------------");
        }
    }

    public void searchStudent(String studentId) {
        Student student = findStudent(studentId);

        if (student != null) {
            student.showInformation();
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }

    // ---------- JSON ----------

    public void saveJson() {
        JsonArray studentsList = new JsonArray();
        for (Student student : students) {
            JsonObject data = new JsonObject();
            data.addProperty("name", student.name);
            data.addProperty("age", student.age);
            data.addProperty("student_id", student.studentId);
            studentsList.add(data);
        }

        JsonArray teachersList = new JsonArray();
        for (Teacher teacher : teachers) {
            JsonObject data = new JsonObject();
            data.addProperty("name", teacher.name);
            data.addProperty("teacher_id", teacher.teacherId);
            teachersList.add(data);
        }

        JsonArray coursesList = new JsonArray();
        for (Course course : courses) {
            JsonArray studentIds = new JsonArray();
            for (Student student : course.students) {
                studentIds.add(student.studentId);
            }

            JsonObject data = new JsonObject();
            data.addProperty("name", course.name);

            if (course.teacher != null) {
                data.addProperty("teacher_id", course.teacher.teacherId);
            } else {
                data.add("teacher_id", JsonNull.INSTANCE);
            }

            data.add("student_ids", studentIds);
            coursesList.add(data);
        }

        writeJson("students.json", studentsList);
        writeJson("teachers.json", teachersList);
        writeJson("courses.json", coursesList);
    }

    private void writeJson(String fileName, JsonArray list) {
        // serializeNulls para que se guarde "teacher_id": null
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName))) {
            gson.toJson(list, writer);
        } catch (IOException e) {
            System.out.println("Error al guardar " + fileName);
        }
    }

    private JsonArray readJson(String fileName) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName))) {
            return JsonParser.parseReader(reader).getAsJsonArray();
        }
    }

    public void loadJson() {
        if (!Files.exists(Paths.get("students.json"))
                || !Files.exists(Paths.get("teachers.json"))
                || !Files.exists(Paths.get("courses.json"))) {
            System.out.println("Todavía no existen archivos guardados.");
            return;
        }

        JsonArray studentsList;
        JsonArray teachersList;
        JsonArray coursesList;

        try {
            studentsList = readJson("students.json");
            teachersList = readJson("teachers.json");
            coursesList = readJson("courses.json");
        } catch (IOException e) {
            System.out.println("Error al leer los archivos guardados.");
            return;
        }

        for (JsonElement element : studentsList) {
            JsonObject data = element.getAsJsonObject();
            Student student = new Student(
                    data.get("name").getAsString(),
                    data.get("age").getAsInt(),
                    data.get("student_id").getAsString());
            students.add(student);
        }

        for (JsonElement element : teachersList) {
            JsonObject data = element.getAsJsonObject();
            Teacher teacher = new Teacher(
                    data.get("name").getAsString(),
                    data.get("teacher_id").getAsString());
            teachers.add(teacher);
        }

        // los cursos se cargan al final porque necesitan a los
        // estudiantes y profesores ya creados
        for (JsonElement element : coursesList) {
            JsonObject data = element.getAsJsonObject();
            Course course = new Course(data.get("name").getAsString());
            courses.add(course);

            if (!data.get("teacher_id").isJsonNull()) {
                Teacher teacher = findTeacher(data.get("teacher_id").getAsString());
                if (teacher != null) {
                    teacher.assignCourse(course);
                }
            }

            for (JsonElement idElement : data.getAsJsonArray("student_ids")) {
                Student student = findStudent(idElement.getAsString());
                if (student != null) {
                    student.enrollCourse(course);
                }
            }
        }
    }

    // ---------- CSV ----------

    // arma una línea del CSV; si un texto tiene coma o comillas lo encierra entre comillas
    private String csvLine(String... fields) {
        String line = "";

        for (int i = 0; i < fields.length; i++) {
            String field = fields[i];

            if (field.contains(",") || field.contains("\"") || field.contains("\n")) {
                field = "\"" + field.replace("\"", "\"\"") + "\"";
            }

            if (i > 0) {
                line += ",";
            }
            line += field;
        }

        return line + "\n";
    }

    public void exportCsv() {
        String text = csvLine("course", "teacher", "student_id", "student_name");

        for (Course course : courses) {
            String teacherName = "";
            if (course.teacher != null) {
                teacherName = course.teacher.name;
            }

            if (course.students.isEmpty()) {
                text += csvLine(course.name, teacherName, "", "");
            }

            for (Student student : course.students) {
                text += csvLine(course.name, teacherName, student.studentId, student.name);
            }
        }

        try {
            Files.writeString(Paths.get("school.csv"), text);
            System.out.println("Archivo school.csv creado.");
        } catch (IOException e) {
            System.out.println("Error al crear school.csv");
        }
    }
}
