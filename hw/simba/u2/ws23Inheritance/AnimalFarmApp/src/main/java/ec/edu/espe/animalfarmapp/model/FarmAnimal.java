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
public class FarmAnimal {
    private int id;
    private String breed;
    private Date bornOnDate;

    @Override
    public String toString() {
        return "id=" + id + ", breed=" + breed + 
                ", borOnDate=" + bornOnDate.getDate() + 
                "/" + (bornOnDate.getMonth()+1) + 
                "/" + (bornOnDate.getYear()+1900)+ ",";
    }

    public FarmAnimal(int id, String breed, Date borOnDate) {
        this.id = id;
        this.breed = breed;
        this.bornOnDate = borOnDate;
    }
    
    
    
    public int getAgeInMonths(){
        return 0;
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the breed
     */
    public String getBreed() {
        return breed;
    }

    /**
     * @param breed the breed to set
     */
    public void setBreed(String breed) {
        this.breed = breed;
    }

    /**
     * @return the borOnDate
     */
    public Date getBorOnDate() {
        return bornOnDate;
    }

    /**
     * @param borOnDate the borOnDate to set
     */
    public void setBorOnDate(Date borOnDate) {
        this.bornOnDate = borOnDate;
    }
    
    
    
}
