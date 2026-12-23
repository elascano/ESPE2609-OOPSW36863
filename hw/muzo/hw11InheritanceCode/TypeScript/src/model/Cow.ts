// @author Lesly Muzo
import {FarmAnimal} from "./FarmAnimal";
export class Cow extends FarmAnimal {
  constructor(public producingMilk:boolean, public litersPerWeek:number, id:number, breed:string, born:Date) { super(id, breed, born); }
  milk():void { console.log("The cow is being milked."); }
  toString():string { return `Cow(${super.toString()}, producingMilk=${this.producingMilk}, liters/week=${this.litersPerWeek})`; }
}
