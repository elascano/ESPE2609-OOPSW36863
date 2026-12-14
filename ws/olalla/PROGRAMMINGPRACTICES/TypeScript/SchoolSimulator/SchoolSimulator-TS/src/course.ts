import { Student } from "./student";
import { Teacher } from "./teacher";

export class Course {

    name: string;
    students: Student[];
    teacher: Teacher | null;

    constructor(name: string) {
        this.name = name;
        this.students = [];
        this.teacher = null;
    }

    addStudents(student: Student): void {
        this.students.push(student);
    }

    showInformation(): void {
        console.log("Curso:", this.name);
        this.showTeacher();
        this.showStudents();
    }

    showStudents(): void {
        console.log("Estudiantes:");

        for (const student of this.students) {
            console.log("-", student.name);
        }
    }

    showTeacher(): void {
        if (this.teacher !== null) {
            console.log("Profesor:", this.teacher.name);
        } else {
            console.log("Profesor: sin asignar");
        }
    }
}
