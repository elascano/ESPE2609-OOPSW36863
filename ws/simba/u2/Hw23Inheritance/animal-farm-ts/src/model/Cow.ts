import {FarmAnimal} from "./FarmAnimal";
export class Cow extends FarmAnimal{
    constructor(
        id: number,
        breed: string,
        bornOnDate: Date,
        private _isProducingMilk: boolean,
        private _litersPerWeek: number
    ){
        super(id,breed,bornOnDate)
    }
    get isProducingMilk(): boolean{
        return this._isProducingMilk;
    }
    set isProducingMilk(value: boolean){
        this._isProducingMilk = value;
    }
    get litersPerWeek(): number{
        return this._litersPerWeek;
    }
    set litersPerWeek(value: number){
        this._litersPerWeek = value;
    }
    public milk(): string {
        if (!this._isProducingMilk) {
            return `Cow #${this.id} is not producing milk right now.`;
        }
        return `Milking cow #${this.id} (${this._litersPerWeek} L/week).`;
    }
    public override getSummary(): string{
        return `[Cow] ${super.getSummary()} | ProducingMilk: ${this._isProducingMilk} | Litters: ${this._litersPerWeek}`;
    }

}