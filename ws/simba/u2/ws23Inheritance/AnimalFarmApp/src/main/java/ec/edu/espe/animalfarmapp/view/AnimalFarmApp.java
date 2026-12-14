/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.animalfarmapp.view;

import ec.edu.espe.animalfarmapp.model.Chicken;
import ec.edu.espe.animalfarmapp.model.Cow;
import ec.edu.espe.animalfarmapp.model.FarmAnimal;
import ec.edu.espe.animalfarmapp.model.Sheep;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.Date;
import java.util.Scanner;



/**
 *
 * @author LABS-ESPE
 */
public class AnimalFarmApp {
    
    public static void main(String[] args){
        System.out.println("Hello This is Danilo Animal Farm!");
        FarmAnimal farmAnimal;
        farmAnimal = new FarmAnimal(1, "holstein", new Date());
        
        System.out.println("my farm animal -->" + farmAnimal);
        
        Chicken chicken = new Chicken(true, 10, true, 2, "Paleesh", new Date());
        System.out.println("chicken -->" + chicken);
        
        FarmAnimal cow = new Cow(true, 100.5F, 3, "holstein", new Date(2022,20,20));
        System.out.println("cow -->" + cow);
        
        FarmAnimal sheep = new Sheep(new Date(), 4.5F, true, 4, "Merino", new Date());
        System.out.println("sheep -->" + sheep);
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<FarmAnimal> animals = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        int opcion = 0;
        do{
            System.out.println("=====Farm Animal=====");
            System.out.println("1. Add Chicken");
            System.out.println("2. Add Cow");
            System.out.println("3. Add Sheep");
            System.out.println("4. List animals");
            System.out.println("5. Exit");
            System.out.println("Select an option:");
            opcion = scanner.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Enter the chick's ID: ");
                    int id = scanner.nextInt();
       
                    System.out.println("Enter the chick's laidEgg: ");
                    int laidEgg = scanner.nextInt();
       
                    System.out.println("Enter the chick's breed: ");
                    String breed = scanner.next();
       
                    System.out.print("Enter the chick's molting status (true/false): ");
                    boolean isMolting = scanner.nextBoolean();
        
                    System.out.print("Enter the chick's Meat status (true/false): ");
                    boolean isMeat = scanner.nextBoolean();
        
                    System.out.print("Enter the chick's date (yyyy-MM-dd): ");
                    String dateStr = scanner.next();
                    java.util.Date date = null;

                    try {
                        date = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
                    } catch (java.text.ParseException e) {
                    System.out.println("Invalid date format. Using current date instead.");
                    date = new java.util.Date();
                    }
                    Chicken newChicken = new Chicken (isMolting, laidEgg, isMeat, id, breed, date);
                    animals.add(newChicken);
                    System.out.println("user ckicken -->" + newChicken);
                    break;
                case 2:
                    System.out.println("Enter the cow's ID: ");
                    int cowId = scanner.nextInt();

                    System.out.println("Enter the cow's breed: ");
                    String cowBreed = scanner.next();

                    System.out.print("Enter the cow's born date (yyyy-MM-dd): ");
                    String cowDateStr = scanner.next();
                    Date cowDate = parseDate(dateFormat, cowDateStr);

                    System.out.print("Is the cow producing milk? (true/false): ");
                    boolean isProducingMilk = scanner.nextBoolean();

                    System.out.print("Enter the liters of milk per week (e.g. 100.5): ");
                    float littersOfMilkPerWeek = scanner.nextFloat();

                    Cow newCow = new Cow(isProducingMilk, littersOfMilkPerWeek, cowId, cowBreed, cowDate);
                    animals.add(newCow);
                    System.out.println("user cow -->" + newCow);
                    break;
                    
                case 3:
                    System.out.println("Enter the sheep's ID: ");
                    int sheepId = scanner.nextInt();

                    System.out.println("Enter the sheep's breed: ");
                    String sheepBreed = scanner.next();

                    System.out.print("Enter the sheep's born date (yyyy-MM-dd): ");
                    String bornDateStr = scanner.next();
                    Date bornDate = parseDate(dateFormat, bornDateStr);

                    System.out.print("Enter the sheep's last shearing date (yyyy-MM-dd): ");
                    String shearingDateStr = scanner.next();
                    Date lastShearing = parseDate(dateFormat, shearingDateStr);

                    System.out.print("Enter the sheep's wool weight in kg (e.g. 4.5): ");
                    float woolWeightKg = scanner.nextFloat();

                    System.out.print("Is the sheep ready to shear? (true/false): ");
                    boolean isReadyToShear = scanner.nextBoolean();

                    Sheep newSheep = new Sheep(lastShearing, woolWeightKg, isReadyToShear, sheepId, sheepBreed, bornDate);
                    animals.add(newSheep);
                    System.out.println("user sheep -->" + newSheep);
                    break;
                case 4:
                    System.out.println("\n===List animals===");
                    if (animals.isEmpty()) {
                        System.out.println("No animals registered yet.");
                    } else {
                        for (FarmAnimal animal : animals) {
                            System.out.println(animal);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Exit successful");
                    break;
            }
        }while (opcion != 5);
    }
    private static Date parseDate(SimpleDateFormat dateFormat, String dateStr) {
        try {
            return dateFormat.parse(dateStr);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Using current date instead.");
            return new Date();
        }
    }
    
}
