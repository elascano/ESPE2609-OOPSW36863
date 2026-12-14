import { Course } from "./course";

export class Student {

    name: string;
    age: number;
    studentId: string;
    courses: Course[];

    constructor(name: string, age: number, studentId: string) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.courses = [];
    }

    enrollCourse(course: Course): void {
        course.addStudents(this);
        this.courses.push(course);
    }

    showInformation(): void {
        console.log("Nombre:", this.name);
        console.log("Edad:", this.age);
        console.log("ID:", this.studentId);
        this.showCourses();
    }

    showCourses(): void {
        console.log("Cursos:");

        for (const course of this.courses) {
            console.log("-", course.name);
        }
    }
}
