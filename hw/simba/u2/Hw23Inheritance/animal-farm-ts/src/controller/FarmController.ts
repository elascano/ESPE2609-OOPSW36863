import { FarmAnimal } from "../model/FarmAnimal";
import { Sheep } from "../model/Sheep";
import { Cow } from "../model/Cow";

export class FarmController {
    private animals: FarmAnimal[] = [];

    public addAnimal(animal: FarmAnimal): void {
        this.animals.push(animal);
    }

    public getAllAnimals(): FarmAnimal[] {
        return this.animals;
    }

    public findById(id: number): FarmAnimal | undefined {
        return this.animals.find((a) => a.id === id);
    }

    public shearSheepById(id: number): string {
        const animal = this.findById(id);
        if (!animal) return `No se encontró ningún animal con ID ${id}.`;
        if (!(animal instanceof Sheep)) return `El animal con ID ${id} no es una oveja.`;
        return animal.shear();
    }

    public milkCowById(id: number): string {
        const animal = this.findById(id);
        if (!animal) return `No se encontró ningún animal con ID ${id}.`;
        if (!(animal instanceof Cow)) return `El animal con ID ${id} no es una vaca.`;
        return animal.milk();
    }
}