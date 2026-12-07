package ec.edu.espe.contactbook.model;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class Contact {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private boolean isKnown;
    private String cellPhoneNumber;
    private String type; //friend/family member/job mate/team mate
    private char gender;
    private ArrayList <String> hobbies;
    private String instagram;
    private Date birthDate;
    private String comments;

    @Override
    public String toString() {
        return  "id= " + getId() + "\n firstName= " + getFirstName() + "\n lastName= " + getLastName() +
                "\n email= " + getEmail() + "\n isKnown= " + isIsKnown() +
                "\n cellPhoneNumber= " + getCellPhoneNumber() + "\n type= " + getType() +
                "\n gender= " + getGender() + "\n hobbies= " + getHobbies() + "\n instagram= " + getInstagram() + "\n birthDate= " + getBirthDate() + "\n comments= " + getComments();
    }


    
    public Contact(int id, String firstName, String lastName, String email, boolean isKnown, String cellPhoneNumber, String type, char gender, ArrayList<String> hobbies, String instagram, Date birthDate, String comments) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.isKnown = isKnown;
        this.cellPhoneNumber = cellPhoneNumber;
        this.type = type;
        this.gender = gender;
        this.hobbies = hobbies;
        this.instagram = instagram;
        this.birthDate = birthDate;
        this.comments = comments;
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
    public String getFirstName() {
        return firstName;
    }

    /**
     * @param firstName the firstName to set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * @return the lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * @param lastName the lastName to set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    /**
     * @return the comments
     */
    public String getComments() {
        return comments;
    }

    /**
     * @param comments the comments to set
     */
    public void setComments(String comments) {
        this.comments = comments;
    }
    
}
