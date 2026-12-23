// @author Lesly Muzo
import {FarmAnimal} from "./FarmAnimal";
export class Pig extends FarmAnimal {
  constructor(public isMeat:boolean, id:number, breed:string, born:Date) { super(id, breed, born); }
  toString():string { return `Pig(${super.toString()}, meat=${this.isMeat})`; }
}
