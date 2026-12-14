import {FarmAnimal} from "./FarmAnimal";
export class Sheep extends FarmAnimal{
    constructor(
        id: number,
        breed: string,
        bornOnDate: Date,
        private _lastShearing: Date,
        private _woolWeightKg: number,
        private _isReadyToShear: boolean
    ){
        super(id, breed, bornOnDate)
    }
    get lastShearing(): Date{
        return this._lastShearing;
    }
    set lastShearing(value: Date){
        this._lastShearing = value;
    }
    get woolWeightKg(): number{
        return this._woolWeightKg;
    }
    set woolWeightKg(value: number){
        this._woolWeightKg = value;
    }
    get isReadyToshear(): boolean{
        return this._isReadyToShear;
    }
    set isReadyToshear(value: boolean){
        this._isReadyToShear = value;
    }
    public shear(): string {
        if (!this._isReadyToShear) {
            return `Sheep #${this.id} is not ready to shear yet.`;
        }
        this._isReadyToShear = false;
        this._lastShearing = new Date();
        return `Sheep #${this.id} sheared successfully (${this._woolWeightKg} kg of wool collected).`;
    }
    public override getSummary(): string{
    
        return `[Sheep] ${super.getSummary()} | Last Shearing: ${this._lastShearing} | Wool Weight: ${this._woolWeightKg} | Ready Toshear: ${this._isReadyToShear}`;
    }
}