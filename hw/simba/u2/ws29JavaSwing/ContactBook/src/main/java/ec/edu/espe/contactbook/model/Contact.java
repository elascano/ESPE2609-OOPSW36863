/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.contactbook.model;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author LABS-ESPE
 */
public class Contact {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private boolean isKnown;
    private String cellPhoneNumber;
    private String type; //friend/family member/ job mate/ team mate
    private char gender;
    private ArrayList<String> hobbies;
    private String instagram;
    private Date birthDate;

    @Override
    public String toString() {
        return "id=" + id + "\n firstname=" + firstName + "\n lastNmae=" + lastName + 
                "\n email=" + email + "\n isKnown=" + isKnown + "\n cellPhoneNumber=" + cellPhoneNumber + "\n type=" + type + "\n gender=" + gender + "\n hobbies=" + hobbies + "\n instagram=" + instagram + "\n birthDate=" + birthDate + '}';
    }

    
    
    public Contact(int id, String firstname, String lastNmae, String email, boolean isKnown, String cellPhoneNumber, String type, char gender, ArrayList<String> hobbies, String instagram, Date birthDate) {
        this.id = id;
        this.firstName = firstname;
        this.lastName = lastNmae;
        this.email = email;
        this.isKnown = isKnown;
        this.cellPhoneNumber = cellPhoneNumber;
        this.type = type;
        this.gender = gender;
        this.hobbies = hobbies;
        this.instagram = instagram;
        this.birthDate = birthDate;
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
     * @return the firstName
     */
    public String getFirstname() {
        return firstName;
    }

    /**
     * @param firstname the firstName to set
     */
    public void setFirstname(String firstname) {
        this.firstName = firstname;
    }

    /**
     * @return the lastName
     */
    public String getLastNmae() {
        return lastName;
    }

    /**
     * @param lastNmae the lastName to set
     */
    public void setLastNmae(String lastNmae) {
        this.lastName = lastNmae;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the isKnown
     */
    public boolean isIsKnown() {
        return isKnown;
    }

    /**
     * @param isKnown the isKnown to set
     */
    public void setIsKnown(boolean isKnown) {
        this.isKnown = isKnown;
    }

    /**
     * @return the cellPhoneNumber
     */
    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }

    /**
     * @param cellPhoneNumber the cellPhoneNumber to set
     */
    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }

    /**
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * @return the gender
     */
    public char getGender() {
        return gender;
    }

    /**
     * @param gender the gender to set
     */
    public void setGender(char gender) {
        this.gender = gender;
    }

    /**
     * @return the hobbies
     */
    public ArrayList<String> getHobbies() {
        return hobbies;
    }

    /**
     * @param hobbies the hobbies to set
     */
    public void setHobbies(ArrayList<String> hobbies) {
        this.hobbies = hobbies;
    }

    /**
     * @return the instagram
     */
    public String getInstagram() {
        return instagram;
    }

    /**
     * @param instagram the instagram to set
     */
    public void setInstagram(String instagram) {
        this.instagram = instagram;
    }

    /**
     * @return the birthDate
     */
    public Date getBirthDate() {
        return birthDate;
    }

    /**
     * @param birthDate the birthDate to set
     */
    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }
    
    
}
