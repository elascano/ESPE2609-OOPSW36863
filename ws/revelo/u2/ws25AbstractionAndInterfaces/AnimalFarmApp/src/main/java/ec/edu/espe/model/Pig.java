package ec.edu.espe.model;

import java.util.Date;

/**
 *
 * @author Erick Revelo, Code Crafters, @ESPE
 */
public class Pig extends FarmAnimal {
    
    //Atributes
    private float weight;
    private boolean isForMeat;
    private float dailyFoodConsumption;    
                   
    //Methods
    @Override
    public void feed(Food food, int amountOfFood) {
        setDailyFoodConsumption(getDailyFoodConsumption() + amountOfFood);
        setWeight(getWeight() + (amountOfFood * 0.25f));
        System.out.println("Feeding the pig with " + amountOfFood + " units of " + food);
    }
    
    public void gainWeight(float extraWeight) {
        setWeight(getWeight() + extraWeight);
        System.out.println("The pig gained " + extraWeight + " kg. Current weight: " + getWeight() + " kg.");
    }

    public boolean isReadyForMarket() {
        boolean ready = isIsForMeat() && getWeight() >= 100.0f;
        System.out.println("Is the pig ready for market? --> " + ready);
        return ready;
    }
    
    public boolean isAdult() {
        boolean adult = getWeight() >= 25.0f;
        System.out.println("Has the pig stopped being a piglet? --> " + adult);
        return adult;
    }

    //toString
    @Override
    public String toString() {
        return "Pig{" + super.toString() + "weight=" + getWeight() + ", isForMeat=" + isIsForMeat() + ", dailyFoodConsumption=" + getDailyFoodConsumption() + '}';
    }   
    
    //Constructor
    public Pig(float weight, boolean isForMeat, float dailyFoodConsumption, int id, String breed, Date bornOnDate) {
        super(id, breed, bornOnDate);
        this.weight = weight;
        this.isForMeat = isForMeat;
        this.dailyFoodConsumption = dailyFoodConsumption;
    }   
    
    //Encapsulate
    /**
     * @return the weight
     */
    public float getWeight() {
        return weight;
    }

    /**
     * @param weight the weight to set
     */
    public void setWeight(float weight) {
        this.weight = weight;
    }

    /**
     * @return the isForMeat
     */
    public boolean isIsForMeat() {
        return isForMeat;
    }

    /**
     * @param isForMeat the isForMeat to set
     */
    public void setIsForMeat(boolean isForMeat) {
        this.isForMeat = isForMeat;
    }

    /**
     * @return the dailyFoodConsumption
     */
    public float getDailyFoodConsumption() {
        return dailyFoodConsumption;
    }

    /**
     * @param dailyFoodConsumption the dailyFoodConsumption to set
     */
    public void setDailyFoodConsumption(float dailyFoodConsumption) {
        this.dailyFoodConsumption = dailyFoodConsumption;
    }

}
