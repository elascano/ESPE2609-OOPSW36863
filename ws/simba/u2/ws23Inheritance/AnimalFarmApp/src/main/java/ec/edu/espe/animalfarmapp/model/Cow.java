/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.animalfarmapp.model;

import java.util.Date;

/**
 *
 * @author LABS-ESPE
 */
public class Cow extends FarmAnimal {
    private boolean isProducingMilk;
    private float littersOfMilkPerWeek;
    
    public void milk(){
        System.out.println("milking the cow");
    }

    public Cow(boolean isProducingMilk, float littersOfMilkPerWeek, int id, String breed, Date borOnDate) {
        super(id, breed, borOnDate);
        this.isProducingMilk = isProducingMilk;
        this.littersOfMilkPerWeek = littersOfMilkPerWeek;
    }

    @Override
    public String toString() {
        return "Cow{" + super.toString() + "isProducingMilk=" + isProducingMilk + ", littersOfMilkPerWeek=" + littersOfMilkPerWeek + '}';
    }

    
    
    /**
     * @return the isProducingMilk
     */
    public boolean isIsProducingMilk() {
        return isProducingMilk;
    }

    /**
     * @param isProducingMilk the isProducingMilk to set
     */
    public void setIsProducingMilk(boolean isProducingMilk) {
        this.isProducingMilk = isProducingMilk;
    }

    /**
     * @return the littersOfMilkPerWeek
     */
    public float getLittersOfMilkPerWeek() {
        return littersOfMilkPerWeek;
    }

    /**
     * @param littersOfMilkPerWeek the littersOfMilkPerWeek to set
     */
    public void setLittersOfMilkPerWeek(float littersOfMilkPerWeek) {
        this.littersOfMilkPerWeek = littersOfMilkPerWeek;
    }
    
}
