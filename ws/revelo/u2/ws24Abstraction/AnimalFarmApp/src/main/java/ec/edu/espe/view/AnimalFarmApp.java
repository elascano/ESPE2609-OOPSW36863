package ec.edu.espe.view;

import ec.edu.espe.model.Chicken;
import ec.edu.espe.model.Cow;
import ec.edu.espe.model.FarmAnimal;
import ec.edu.espe.model.Food;
import ec.edu.espe.model.Pig;
import ec.edu.espe.model.Sheep;
import java.util.Date;

/**
 *
 * @author Erick Revelo, Code Crafters, @ESPE
 */
public class AnimalFarmApp {
    
    public static void main(String[] args){
        
        System.out.println("Hello, this is Erick's farm");
        FarmAnimal farmAnimal;
        Date bornOnDate = new Date(2020, 10, 10);
        Food food = new Food("corn");
        
        farmAnimal = new Cow(true, 50.3F, 1, "holstein", bornOnDate);
        
        System.out.println("farmAnimal is a --> " + farmAnimal.getClass());
        
        System.out.println("My farm animal --> " + farmAnimal);
        
        Chicken chicken = new Chicken(true, 10, true, 2, "Paleesh", bornOnDate);        
        System.out.println("Chicken --> " + chicken);
        chicken.layAnEgg();
        
        Cow cow = new Cow(true, 100.5F, 3, "holstein", new Date());
        System.out.println("Cow --> " + cow);
        cow.milk(10);
        
        System.out.println("Cow is a -->" + chicken.getClass().getSimpleName());
        System.out.println("Chicken is a -->" + cow.getClass().getSimpleName());
        System.out.println("Farm Animal is a -->" + chicken.getClass().getSimpleName());
        
        chicken.feed(food, 1);
        
        food = new Food("Hay");
        cow.feed(food, 2);
        
        cow.milk();
        cow.milk(3.2F);
        cow.milk(5);
        cow.milk(1,bornOnDate);
        
        
        //Pig
        Pig pig = new Pig(22.5f, true, 1.5f, 3, "Landrace", new Date(124, 5, 10));
        System.out.println("Pig --> " + pig);

        pig.isAdult();  
        pig.feed(new Food("corn and soybean"), 4);
        pig.gainWeight(80.0f);
        pig.isAdult();
        pig.isReadyForMarket();
        
        //Sheep
        Sheep sheep = new Sheep(1.5f, false, "White", true, 4, "Merino", new Date(123, 8, 15));
        System.out.println("Sheep --> " + sheep);

        sheep.isReadyToShear();
        sheep.feed(new Food("clover and hay"), 3);
        sheep.growWool(0.5f);
        sheep.isReadyToShear();
        sheep.shear();
        sheep.shear();
    }
    
    
}
