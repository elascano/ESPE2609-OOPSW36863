// @author Lesly Muzo
import {FarmAnimal} from "../model/FarmAnimal";
import {Chicken} from "../model/Chicken";
import {Cow} from "../model/Cow";
import {Pig} from "../model/Pig";
import {Sheep} from "../model/Sheep";

const animals:FarmAnimal[] = [
  new FarmAnimal(1,"Holstein",new Date(2022,2,10)),
  new Chicken(false,20,true,2,"Plymouth Rock",new Date(2023,4,2)),
  new Cow(true,120.5,3,"Jersey",new Date(2020,7,14)),
  new Pig(true,4,"Duroc",new Date(2021,1,1)),
  new Sheep(new Date(2024,0,10),5,"Texel",new Date(2022,8,7))
];
animals.forEach(a => { console.log(a.toString()); console.log("Age in months:",a.getAgeInMonths()); });
