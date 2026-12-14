/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.model;
import javax.swing.text.Document;
import org.bson.Document;
/**
 *
 * @author LABS-ESPE
 */
public class Tree {
    private int id;
    private String name;
    private double tall;
    private double weight;

    public Tree(int id, String name, double tall, double weight) {
        this.id = id;
        this.name = name;
        this.tall = tall;
        this.weight = weight;
    }

    public double calculateWeight(double weight, double tall){
        return this.weight = weight*tall;
    }
    @Override
    public String toString() {
        return "Tree{" + "id=" + id + ", name=" + name + ", tall=" + tall + ", weight=" + weight + '}';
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
     * @return the Name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the Name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the tall
     */
    public double getTall() {
        return tall;
    }

    /**
     * @param tall the tall to set
     */
    public void setTall(double tall) {
        this.tall = tall;
    }

    /**
     * @return the weight
     */
    public double getWeight() {
        return weight;
    }

    /**
     * @param weight the weight to set
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    public Document toDocument() {
        return new Document("id", id)
                .append("name", name)
                .append("tall", tall)
                .append("weight", weight);
    }
    
    public static Tree fromDocument(Document document){
        return new Tree(
                document.getString("id"),
                document.getString("name"),
                ((Number)document.get("tall")).doubleValue(),
                ((Number)document.get("weight")).doubleValue(),
    }
    
}
