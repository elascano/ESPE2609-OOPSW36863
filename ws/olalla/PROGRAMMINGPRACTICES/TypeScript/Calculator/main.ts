import { Operations } from "./operations";
import * as readline from "readline";

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

const operations = new Operations();

function ask(question: string): Promise<string> {
    return new Promise(resolve => {
        rl.question(question, resolve);
    });
}

async function main(): Promise<void> {

    let bandera: boolean = true;

    console.log("===== CALCULADORA =====");

    while (bandera) {

        console.log("\nSeleccione la operación que desea realizar:");
        console.log("1. Suma");
        console.log("2. Resta");
        console.log("3. Multiplicación");
        console.log("4. División");
        console.log("5. Salir");

        const op: number = Number(await ask("Ingrese una opción (1-5): "));

        if (![1, 2, 3, 4, 5].includes(op)) {
            console.log("Por favor, ingrese una opción válida.");
            continue;
        }

        if (op === 5) {
            bandera = false;
            console.log("Saliendo de la calculadora...");
            continue;
        }

        const num1: number = Number(await ask("Ingrese el primer número: "));
        const num2: number = Number(await ask("Ingrese el segundo número: "));

        if (isNaN(num1) || isNaN(num2)) {
            console.log("Por favor, ingrese números válidos.");
            continue;
        }

        try {

            let result: number;

            switch (op) {

                case 1:
                    result = operations.add(num1, num2);
                    console.log("La suma es:", result);
                    break;

                case 2:
                    result = operations.subtract(num1, num2);
                    console.log("La resta es:", result);
                    break;

                case 3:
                    result = operations.multiply(num1, num2);
                    console.log("La multiplicación es:", result);
                    break;

                case 4:
                    result = operations.divide(num1, num2);
                    console.log("La división es:", result);
                    break;
            }

        } catch (error) {
            if (error instanceof Error) {
                console.log(error.message);
            }
        }

        const respuesta: string = await ask("¿Desea realizar otra operación? (s/n): ");

        if (respuesta.toLowerCase() === "n") {
            bandera = false;
            console.log("Saliendo de la calculadora...");
        }
    }

    rl.close();
}

main();