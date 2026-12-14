import * as readline from "node:readline/promises";
import { stdin as input, stdout as output } from "node:process";
import { FarmController } from "../controller/FarmController";
import { Chicken } from "../model/Chicken";
import { Cow } from "../model/Cow";
import { Sheep } from "../model/Sheep";

const rl = readline.createInterface({ input, output });
const farm = new FarmController();

function parseDate(text: string): Date {
    const date = new Date(text);
    return isNaN(date.getTime()) ? new Date() : date;
}

function parseBool(text: string): boolean {
    return ["true", "yes", "y", "1"].includes(text.trim().toLowerCase());
}

async function promptBaseData() {
    const id = Number(await rl.question("ID: "));
    const breed = await rl.question("Breed: ");
    const bornOnDate = parseDate(await rl.question("Born on date (YYYY-MM-DD): "));
    return { id, breed, bornOnDate };
}

async function run(): Promise<void> {
    let option = "";

    while (option !== "7") {
        console.log("\n=== ANIMAL FARM (TypeScript) ===");
        console.log("1. Add Chicken");
        console.log("2. Add Cow");
        console.log("3. Add Sheep");
        console.log("4. List all animals");
        console.log("5. Milk Cow (by ID)");
        console.log("6. Shear Sheep (by ID)");
        console.log("7. Exit");

        option = (await rl.question("Select an option: ")).trim();

        switch (option) {
            case "1": {
                const { id, breed, bornOnDate } = await promptBaseData();
                const isMolting = parseBool(await rl.question("Is it molting? (yes/no): "));
                const eggsPerMonth = Number(await rl.question("Eggs per month: "));
                const isMeat = parseBool(await rl.question("Is it for meat? (yes/no): "));

                farm.addAnimal(new Chicken(id, breed, bornOnDate, isMolting, eggsPerMonth, isMeat));
                console.log("Chicken registered successfully.");
                break;
            }
            case "2": {
                const { id, breed, bornOnDate } = await promptBaseData();
                const isProducingMilk = parseBool(await rl.question("Is it producing milk? (yes/no): "));
                const litersPerWeek = Number(await rl.question("Liters of milk per week: "));

                farm.addAnimal(new Cow(id, breed, bornOnDate, isProducingMilk, litersPerWeek));
                console.log("Cow registered successfully.");
                break;
            }
            case "3": {
                const { id, breed, bornOnDate } = await promptBaseData();
                const lastShearing = parseDate(await rl.question("Last shearing date (YYYY-MM-DD): "));
                const woolWeightKg = Number(await rl.question("Wool weight (kg): "));
                const isReadyToShear = parseBool(await rl.question("Is it ready to shear? (yes/no): "));

                farm.addAnimal(new Sheep(id, breed, bornOnDate, lastShearing, woolWeightKg, isReadyToShear));
                console.log("Sheep registered successfully.");
                break;
            }
            case "4": {
                console.log("\n--- Animal List ---");
                const list = farm.getAllAnimals();
                if (list.length === 0) {
                    console.log("No animals registered yet.");
                } else {
                    list.forEach((animal) => console.log(animal.getSummary()));
                }
                break;
            }
            case "5": {
                const id = Number(await rl.question("Enter the cow's ID: "));
                console.log(farm.milkCowById(id));
                break;
            }
            case "6": {
                const id = Number(await rl.question("Enter the sheep's ID: "));
                console.log(farm.shearSheepById(id));
                break;
            }
            case "7":
                console.log("Exiting...");
                break;
            default:
                console.log("Invalid option.");
        }
    }

    rl.close();
}

run();