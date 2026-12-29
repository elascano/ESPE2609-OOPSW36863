package ec.edu.espe.speakerapp.model;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class Speaker {
    
    //Constructor
    public Speaker(int id, String name, String model, boolean bluetooth, float price) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.bluetooth = bluetooth;
        this.price = price;
    }


    //Encapsulation
    private int id;
    private String name;
    private String model;
    private boolean bluetooth;
    private float price;

    //getters and setters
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
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the model
     */
    public String getModel() {
        return model;
    }

    /**
     * @param model the model to set
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * @return the bluetooth
     */
    public boolean isBluetooth() {
        return bluetooth;
    }

    /**
     * @param bluetooth the bluetooth to set
     */
    public void setBluetooth(boolean bluetooth) {
        this.bluetooth = bluetooth;
    }

    /**
     * @return the price
     */
    public float getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(float price) {
        this.price = price;
    }
}
