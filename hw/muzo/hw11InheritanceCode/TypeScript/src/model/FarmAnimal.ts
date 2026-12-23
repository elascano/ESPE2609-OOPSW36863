// @author Lesly Muzo
export class FarmAnimal {
  constructor(public id:number, public breed:string, public bornOnDate:Date) {}
  getAgeInMonths():number {
    const now = new Date();
    let months = (now.getFullYear()-this.bornOnDate.getFullYear())*12 + now.getMonth()-this.bornOnDate.getMonth();
    if (now.getDate() < this.bornOnDate.getDate()) months--;
    return Math.max(0, months);
  }
  toString():string { return `id=${this.id}, breed=${this.breed}, born=${this.bornOnDate.toDateString()}`; }
}
