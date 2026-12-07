package ec.edu.espe.model;

import java.util.Date;

/**
 *
 * @author Erick Revelo, Code Crafters, @ESPE
 */
public class Sheep extends FarmAnimal {
   
    //Atributes
    private float woolWeight;
    private boolean isSheared;
    private String woolColor;
    private boolean isForWool;    
    
    //Methods
    @Override
    public void feed(Food food, int amountOfFood) {
        woolWeight += (amountOfFood * 0.1f);
        isSheared = false;
        System.out.println("Feeding the sheep with " + amountOfFood + " units of " + food);
    }        
    
    public void shear() {
        if (!isIsSheared() && getWoolWeight() > 0.0f) {
            System.out.println("Shearing the sheep. Collected " + getWoolWeight() + " kg of " + getWoolColor() + " wool.");
            setWoolWeight(0.0f);
            setIsSheared(true);
        } else {
            System.out.println("The sheep has already been sheared or has no wool.");
        }
    }
    
    public void growWool(float extraWool) {
        setWoolWeight(getWoolWeight() + extraWool);
        setIsSheared(false);
        System.out.println("The sheep grew " + extraWool + " kg of wool. Current wool weight: " + getWoolWeight() + " kg.");
    }

    public boolean isReadyToShear() {
        boolean ready = isIsForWool() && !isIsSheared() && getWoolWeight() >= 2.0f;
        System.out.println("Is the sheep ready to shear? --> " + ready);
        return ready;
    }
    
    //toString
    @Override
    public String toString() {
        return "Sheep{" + super.toString() + "woolWeight=" + getWoolWeight() + ", isSheared=" + isIsSheared() + ", woolColor=" + getWoolColor() + ", isForWool=" + isIsForWool() + '}';
    }
    
    
    //Constructor 
    public Sheep(float woolWeight, boolean isSheared, String woolColor, boolean isForWool, int id, String breed, Date bornOnDate) {
        super(id, breed, bornOnDate);
        this.woolWeight = woolWeight;
        this.isSheared = isSheared;
        this.woolColor = woolColor;
        this.isForWool = isForWool;
    }
    
    //Encapsulate

    /**
     * @return the woolWeight
     */
    public float getWoolWeight() {
        return woolWeight;
    }

    /**
     * @param woolWeight the woolWeight to set
     */
    public void setWoolWeight(float woolWeight) {
        this.woolWeight = woolWeight;
    }

    /**
     * @return the isSheared
     */
    public boolean isIsSheared() {
        return isSheared;
    }

    /**
     * @param isSheared the isSheared to set
     */
    public void setIsSheared(boolean isSheared) {
        this.isSheared = isSheared;
    }

    /**
     * @return the woolColor
     */
    public String getWoolColor() {
        return woolColor;
    }

    /**
     * @param woolColor the woolColor to set
     */
    public void setWoolColor(String woolColor) {
        this.woolColor = woolColor;
    }

    /**
     * @return the isForWool
     */
    public boolean isIsForWool() {
        return isForWool;
    }

    /**
     * @param isForWool the isForWool to set
     */
    public void setIsForWool(boolean isForWool) {
        this.isForWool = isForWool;
    }

}
