
package ec.edu.espe.speakerapp.model;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class Speaker {
    private int id;
    private String name;
    private String model;
    private float price;
    private boolean bluetooth;

    public Speaker(int id, String name, String model, float price, boolean bluetooth) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.price = price;
        this.bluetooth = bluetooth;
    }

    public Speaker() {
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

    @Override
    public String toString() {
        return "Speaker{" + "id=" + id 
                + ", name=" + name 
                + ", model=" + model 
                + ", price=" + price 
                + ", bluetooth=" + bluetooth + '}';
    }
    
    
}
