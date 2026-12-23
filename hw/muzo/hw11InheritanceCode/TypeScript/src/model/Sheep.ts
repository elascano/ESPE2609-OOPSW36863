// @author Lesly Muzo
import {FarmAnimal} from "./FarmAnimal";
export class Sheep extends FarmAnimal {
  constructor(public lastShearing:Date, id:number, breed:string, born:Date) { super(id, breed, born); }
  toString():string { return `Sheep(${super.toString()}, lastShearing=${this.lastShearing.toDateString()})`; }
}
