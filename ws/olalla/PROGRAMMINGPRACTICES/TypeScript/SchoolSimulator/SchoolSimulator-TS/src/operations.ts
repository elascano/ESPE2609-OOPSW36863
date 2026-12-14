import * as fs from "fs";

import { Student } from "./student";
import { Teacher } from "./teacher";
import { Course } from "./course";

export class Operations {

    students: Student[];
    teachers: Teacher[];
    courses: Course[];

    constructor() {
        this.students = [];
        this.teachers = [];
        this.courses = [];
    }

    // ---------- Buscar ----------

    findStudent(studentId: string): Student | null {
        for (const student of this.students) {
            if (student.studentId === studentId) {
                return student;
            }
        }
        return null;
    }

    findTeacher(teacherId: string): Teacher | null {
        for (const teacher of this.teachers) {
            if (teacher.teacherId === teacherId) {
                return teacher;
            }
        }
        return null;
    }

    findCourse(name: string): Course | null {
        for (const course of this.courses) {
            if (course.name.toLowerCase() === name.toLowerCase()) {
                return course;
            }
        }
        return null;
    }

    // ---------- Registrar ----------

    addStudent(name: string, age: number, studentId: string): void {
        if (this.findStudent(studentId) !== null) {
            console.log("Ya existe un estudiante con ese ID.");
            return;
        }

        this.students.push(new Student(name, age, studentId));
        this.saveJson();
        console.log("Estudiante registrado correctamente.");
    }

    addTeacher(name: string, teacherId: string): void {
        if (this.findTeacher(teacherId) !== null) {
            console.log("Ya existe un profesor con ese ID.");
            return;
        }

        this.teachers.push(new Teacher(name, teacherId));
        this.saveJson();
        console.log("Profesor registrado correctamente.");
    }

    addCourse(name: string): void {
        if (this.findCourse(name) !== null) {
            console.log("Ya existe un curso con ese nombre.");
            return;
        }

        this.courses.push(new Course(name));
        this.saveJson();
        console.log("Curso creado correctamente.");
    }

    // ---------- Relacionar ----------

    enrollStudent(studentId: string, courseName: string): void {
        const student = this.findStudent(studentId);
        const course = this.findCourse(courseName);

        if (student === null) {
            console.log("Estudiante no encontrado.");
        } else if (course === null) {
            console.log("Curso no encontrado.");
        } else if (student.courses.includes(course)) {
            console.log("El estudiante ya está en ese curso.");
        } else {
            student.enrollCourse(course);
            this.saveJson();
            console.log("Estudiante inscrito correctamente.");
        }
    }

    assignTeacher(teacherId: string, courseName: string): void {
        const teacher = this.findTeacher(teacherId);
        const course = this.findCourse(courseName);

        if (teacher === null) {
            console.log("Profesor no encontrado.");
        } else if (course === null) {
            console.log("Curso no encontrado.");
        } else {
            // si el curso ya tenía profesor, se le quita el curso
            if (course.teacher !== null) {
                const index = course.teacher.courses.indexOf(course);
                course.teacher.courses.splice(index, 1);
            }

            teacher.assignCourse(course);
            this.saveJson();
            console.log("Profesor asignado correctamente.");
        }
    }

    // ---------- Mostrar ----------

    showStudents(): void {
        for (const student of this.students) {
            student.showInformation();
            console.log("--------------------");
        }
    }

    showTeachers(): void {
        for (const teacher of this.teachers) {
            teacher.showInformation();
            console.log("--------------------");
        }
    }

    showCourses(): void {
        for (const course of this.courses) {
            course.showInformation();
            console.log("--------------------");
        }
    }

    searchStudent(studentId: string): void {
        const student = this.findStudent(studentId);

        if (student !== null) {
            student.showInformation();
        } else {
            console.log("Estudiante no encontrado.");
        }
    }

    // ---------- JSON ----------

    saveJson(): void {
        const studentsList: any[] = [];
        for (const student of this.students) {
            studentsList.push({
                name: student.name,
                age: student.age,
                student_id: student.studentId
            });
        }

        const teachersList: any[] = [];
        for (const teacher of this.teachers) {
            teachersList.push({
                name: teacher.name,
                teacher_id: teacher.teacherId
            });
        }

        const coursesList: any[] = [];
        for (const course of this.courses) {
            const studentIds: string[] = [];
            for (const student of course.students) {
                studentIds.push(student.studentId);
            }

            let teacherId = null;
            if (course.teacher !== null) {
                teacherId = course.teacher.teacherId;
            }

            coursesList.push({
                name: course.name,
                teacher_id: teacherId,
                student_ids: studentIds
            });
        }

        fs.writeFileSync("students.json", JSON.stringify(studentsList, null, 4), "utf-8");
        fs.writeFileSync("teachers.json", JSON.stringify(teachersList, null, 4), "utf-8");
        fs.writeFileSync("courses.json", JSON.stringify(coursesList, null, 4), "utf-8");
    }

    loadJson(): void {
        if (!fs.existsSync("students.json") ||
            !fs.existsSync("teachers.json") ||
            !fs.existsSync("courses.json")) {
            console.log("Todavía no existen archivos guardados.");
            return;
        }

        const studentsList = JSON.parse(fs.readFileSync("students.json", "utf-8"));
        const teachersList = JSON.parse(fs.readFileSync("teachers.json", "utf-8"));
        const coursesList = JSON.parse(fs.readFileSync("courses.json", "utf-8"));

        for (const data of studentsList) {
            const student = new Student(data.name, data.age, data.student_id);
            this.students.push(student);
        }

        for (const data of teachersList) {
            const teacher = new Teacher(data.name, data.teacher_id);
            this.teachers.push(teacher);
        }

        // los cursos se cargan al final porque necesitan a los
        // estudiantes y profesores ya creados
        for (const data of coursesList) {
            const course = new Course(data.name);
            this.courses.push(course);

            const teacher = this.findTeacher(data.teacher_id);
            if (teacher !== null) {
                teacher.assignCourse(course);
            }

            for (const studentId of data.student_ids) {
                const student = this.findStudent(studentId);
                if (student !== null) {
                    student.enrollCourse(course);
                }
            }
        }
    }

    // ---------- CSV ----------

    // arma una línea del CSV; si un texto tiene coma o comillas lo encierra entre comillas
    csvLine(fields: string[]): string {
        let line = "";

        for (let i = 0; i < fields.length; i++) {
            let field = fields[i];

            if (field.includes(",") || field.includes("\"") || field.includes("\n")) {
                field = "\"" + field.replace(/"/g, "\"\"") + "\"";
            }

            if (i > 0) {
                line += ",";
            }
            line += field;
        }

        return line + "\n";
    }

    exportCsv(): void {
        let text = this.csvLine(["course", "teacher", "student_id", "student_name"]);

        for (const course of this.courses) {
            let teacherName = "";
            if (course.teacher !== null) {
                teacherName = course.teacher.name;
            }

            if (course.students.length === 0) {
                text += this.csvLine([course.name, teacherName, "", ""]);
            }

            for (const student of course.students) {
                text += this.csvLine([
                    course.name,
                    teacherName,
                    student.studentId,
                    student.name
                ]);
            }
        }

        fs.writeFileSync("school.csv", text, "utf-8");
        console.log("Archivo school.csv creado.");
    }
}
