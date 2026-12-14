import * as readline from "readline/promises";

import { Operations } from "./operations";

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

// pide un número; si lo escrito no es un número entero devuelve NaN
async function askNumber(message: string): Promise<number> {
    const text = (await rl.question(message)).trim();

    if (text === "") {
        return NaN;
    }

    return Number(text);
}

async function main(): Promise<void> {

    const ops = new Operations();
    ops.loadJson();
    let bandera = true;

    while (bandera) {

        console.log("\n===== SISTEMA UNIVERSITARIO =====");
        console.log("1. Registrar estudiante");
        console.log("2. Registrar profesor");
        console.log("3. Crear curso");
        console.log("4. Inscribir estudiante en curso");
        console.log("5. Asignar profesor a curso");
        console.log("6. Mostrar estudiantes");
        console.log("7. Mostrar profesores");
        console.log("8. Mostrar cursos");
        console.log("9. Buscar estudiante por ID");
        console.log("10. Exportar CSV");
        console.log("0. Salir");

        const option = await askNumber("Seleccione una opción: ");

        if (!Number.isInteger(option)) {
            console.log("Debe ingresar un número.");
            continue;
        }

        if (option === 1) {
            const name = await rl.question("Ingrese el nombre: ");
            const age = await askNumber("Ingrese la edad: ");

            if (!Number.isInteger(age)) {
                console.log("La edad debe ser un número.");
                continue;
            }

            const studentId = await rl.question("Ingrese el ID: ");
            ops.addStudent(name, age, studentId);

        } else if (option === 2) {
            const name = await rl.question("Ingrese el nombre: ");
            const teacherId = await rl.question("Ingrese el ID: ");
            ops.addTeacher(name, teacherId);

        } else if (option === 3) {
            const name = await rl.question("Ingrese el nombre del curso: ");
            ops.addCourse(name);

        } else if (option === 4) {
            const studentId = await rl.question("ID del estudiante: ");
            const courseName = await rl.question("Nombre del curso: ");
            ops.enrollStudent(studentId, courseName);

        } else if (option === 5) {
            const teacherId = await rl.question("ID del profesor: ");
            const courseName = await rl.question("Nombre del curso: ");
            ops.assignTeacher(teacherId, courseName);

        } else if (option === 6) {
            ops.showStudents();

        } else if (option === 7) {
            ops.showTeachers();

        } else if (option === 8) {
            ops.showCourses();

        } else if (option === 9) {
            const studentId = await rl.question("Ingrese el ID del estudiante a buscar: ");
            ops.searchStudent(studentId);

        } else if (option === 10) {
            ops.exportCsv();

        } else if (option === 0) {
            bandera = false;
            console.log("Saliendo del sistema...");

        } else {
            console.log("Opción inválida.");
        }
    }

    rl.close();
}

main();
