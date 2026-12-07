package ec.edu.espe.model;

import java.util.Date;

/**
 *
 * @author Erick Revelo, Code Crafters, @ESPE
 */
public class Cow extends FarmAnimal implements grazeAnimal{   
    
    //Atributes
    private boolean isProducingMilk;
    private float litersOfMilkForWeek;   
    
    //Methods
    @Override
    public void feed(Food food, int amountOfFood) {
        System.out.println("feeding a cow in the stable with --> " + food );
    }   
    
    @Override
    public void graze(Location location) {
        System.out.println("senidng the cow to eat grass --> " + location);
    }
    
    
    public void milk(int amountOfLiters){
        amountOfLiters += amountOfLiters;
        System.out.println("Milking the cow for " + amountOfLiters + "liters");
    }
    
    
    public void milk(float amountOfLiters){
        litersOfMilkForWeek += amountOfLiters;
        System.out.println("milking the cow ");
    }
    
    public void milk(){
        System.out.println("milking the cow as I need ");
    }
    
    public void milk(int amountOfLiters, Date hour){
        System.out.println("milking the cow for " + amountOfLiters + " liters, at " + hour.getHours()+ ": " + hour.getMinutes());
    }  
                        
    //toString
    @Override
    public String toString() {
        return "Cow{" + super.toString() + "isProducingMilk=" + isIsProducingMilk() + ", litersOfMilkForWeek=" + getLitersOfMilkForWeek() + '}';
    }    
    
    //Constructor
    public Cow(boolean isProducingMilk, float litersOfMilkForWeek, int id, String breed, Date bornOnDate) {
        super(id, breed, bornOnDate);
        this.isProducingMilk = isProducingMilk;
        this.litersOfMilkForWeek = litersOfMilkForWeek;
    }
    
    //Encapsulate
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
     * @return the litersOfMilkForWeek
     */
    public float getLitersOfMilkForWeek() {
        return litersOfMilkForWeek;
    }

    /**
     * @param litersOfMilkForWeek the litersOfMilkForWeek to set
     */
    public void setLitersOfMilkForWeek(float litersOfMilkForWeek) {
        this.litersOfMilkForWeek = litersOfMilkForWeek;
    }
 
}
