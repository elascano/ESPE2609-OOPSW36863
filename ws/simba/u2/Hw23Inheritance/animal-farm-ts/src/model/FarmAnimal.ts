export class FarmAnimal {
    constructor(
        private _id: number,
        private _breed: string,
        private _bornOnDate: Date
    ) {}

    get id(): number {
        return this._id;
    }

    set id(value: number) {
        this._id = value;
    }

    get breed(): string {
        return this._breed;
    }

    set breed(value: string) {
        this._breed = value;
    }

    get bornOnDate(): Date {
        return this._bornOnDate;
    }

    set bornOnDate(value: Date) {
        this._bornOnDate = value;
    }

    public getAgeInMonths(): number {
        const now = new Date();
        const yearsDiff = now.getFullYear() - this._bornOnDate.getFullYear();
        const monthsDiff = now.getMonth() - this._bornOnDate.getMonth();
        return Math.max(0, yearsDiff * 12 + monthsDiff);
    }

    public getSummary(): string {
        const formattedDate = this._bornOnDate.toISOString().split("T")[0];
        return `ID: ${this._id} | Raza: ${this._breed} | Nacimiento: ${formattedDate}`;
    }

}