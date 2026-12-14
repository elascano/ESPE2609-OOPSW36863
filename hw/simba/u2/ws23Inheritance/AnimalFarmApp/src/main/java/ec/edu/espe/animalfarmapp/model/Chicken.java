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
public class Chicken extends FarmAnimal{
    private boolean isMolting;
    private int numberOfLaidEggInAMonth;
    private boolean isMeat;

    public Chicken(boolean isMolting, int numberOfLaidEggInAMonth, boolean isMeat, int id, String breed, Date borOnDate) {
        super(id, breed, borOnDate);
        this.isMolting = isMolting;
        this.numberOfLaidEggInAMonth = numberOfLaidEggInAMonth;
        this.isMeat = isMeat;
    }

    @Override
    public String toString() {
        return "Chicken{" + super.toString() + "isMolting=" + isMolting + 
                ", numberOfLaidEggInAMonth=" + numberOfLaidEggInAMonth + ", isMeat=" + isMeat + '}';
    }

    
    /**
     * @return the isMolting
     */
    public boolean isIsMolting() {
        return isMolting;
    }

    /**
     * @param isMolting the isMolting to set
     */
    public void setIsMolting(boolean isMolting) {
        this.isMolting = isMolting;
    }

    /**
     * @return the numberOfLaidEggInAMonth
     */
    public int getNumberOfLaidEggInAMonth() {
        return numberOfLaidEggInAMonth;
    }

    /**
     * @param numberOfLaidEggInAMonth the numberOfLaidEggInAMonth to set
     */
    public void setNumberOfLaidEggInAMonth(int numberOfLaidEggInAMonth) {
        this.numberOfLaidEggInAMonth = numberOfLaidEggInAMonth;
    }

    /**
     * @return the isMeat
     */
    public boolean isIsMeat() {
        return isMeat;
    }

    /**
     * @param isMeat the isMeat to set
     */
    public void setIsMeat(boolean isMeat) {
        this.isMeat = isMeat;
    }
    
   
    
    
}
