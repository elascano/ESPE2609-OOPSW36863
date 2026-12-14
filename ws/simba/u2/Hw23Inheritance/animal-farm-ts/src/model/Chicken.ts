import {FarmAnimal} from "./FarmAnimal";
export class Chicken extends FarmAnimal{
    constructor(
        id: number,
        breed: string,
        bornOnDate: Date,
        private _isMolting: boolean,
        private _eggsPerMonth: number,
        private _isMeat: boolean
    ){
        super(id, breed, bornOnDate);
    }
    get isMolting(): boolean{
        return this._isMolting;
    }
    set isMolting(value: boolean){
        this._isMolting = value;
    }
     get eggsPerMonth(): number{
        return this._eggsPerMonth; 
    }
    set eggsPerMonth(value: number){
        this._eggsPerMonth = value;
    }
    get isMeat(): boolean{
        return this._isMeat;
    }
    set isMeat(value: boolean){
        this._isMeat = value;
    }
    public override getSummary(): string{
        return `[Chicken] ${super.getSummary()} | Molting: ${this._isMolting} | egg/month: ${this._eggsPerMonth} | Meat: ${this._isMeat}`;
    }
}