/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.animalfarmapp.model;

import java.util.Date;

/**
 *
 * @author Danilo Simba, @ESPE
 */
public class Sheep extends FarmAnimal{
    private Date lastShearing;
    private float woolWeightKg;
    private boolean isReadyToShear;

    public Sheep(Date lastShearing, float woolWeightKg, boolean isReadyToShear, int id, String breed, Date borOnDate) {
        super(id, breed, borOnDate);
        this.lastShearing = lastShearing;
        this.woolWeightKg = woolWeightKg;
        this.isReadyToShear = isReadyToShear;
    }

    public void sheep(){
        System.out.println("shearing the sheep");
        this.isReadyToShear = false;
        this.lastShearing = new Date();
    }
    
    @Override
    public String toString() {
        return "Sheep{" + super.toString() + "lastShearing=" + lastShearing + ", woolWeightKg=" + woolWeightKg + ", isReadyToShear=" + isReadyToShear + '}';
    }

    
    /**
     * @return the lastShearing
     */
    public Date getLastShearing() {
        return lastShearing;
    }

    /**
     * @param lastShearing the lastShearing to set
     */
    public void setLastShearing(Date lastShearing) {
        this.lastShearing = lastShearing;
    }

    /**
     * @return the woolWeightKg
     */
    public float getWoolWeightKg() {
        return woolWeightKg;
    }

    /**
     * @param woolWeightKg the woolWeightKg to set
     */
    public void setWoolWeightKg(float woolWeightKg) {
        this.woolWeightKg = woolWeightKg;
    }

    /**
     * @return the isReadyToShear
     */
    public boolean isIsReadyToShear() {
        return isReadyToShear;
    }

    /**
     * @param isReadyToShear the isReadyToShear to set
     */
    public void setIsReadyToShear(boolean isReadyToShear) {
        this.isReadyToShear = isReadyToShear;
    }
    
    
}
