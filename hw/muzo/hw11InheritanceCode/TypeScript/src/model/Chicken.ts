// @author Lesly Muzo
import {FarmAnimal} from "./FarmAnimal";
export class Chicken extends FarmAnimal {
  constructor(public molting:boolean, public eggsPerMonth:number, public isMeat:boolean, id:number, breed:string, born:Date) {
    super(id, breed, born);
  }
  toString():string { return `Chicken(${super.toString()}, molting=${this.molting}, eggs=${this.eggsPerMonth}, meat=${this.isMeat})`; }
}
