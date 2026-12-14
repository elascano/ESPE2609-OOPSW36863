import { Course } from "./course";

export class Teacher {

    name: string;
    teacherId: string;
    courses: Course[];

    constructor(name: string, teacherId: string) {
        this.name = name;
        this.teacherId = teacherId;
        this.courses = [];
    }

    assignCourse(course: Course): void {
        course.teacher = this;
        this.courses.push(course);
    }

    showInformation(): void {
        console.log("Nombre:", this.name);
        console.log("ID:", this.teacherId);
        this.showCourses();
    }

    showCourses(): void {
        console.log("Cursos:");

        for (const course of this.courses) {
            console.log("-", course.name);
        }
    }
}
