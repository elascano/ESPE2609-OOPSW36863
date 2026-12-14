/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.model;

import java.util.List;

/**
 *
 * @author LABS-ESPE
 */
public class D {
    private List<E> eList;
    private List<F> fList;

    /**
     * @return the eList
     */
    public List<E> geteList() {
        return eList;
    }

    /**
     * @param eList the eList to set
     */
    public void seteList(List<E> eList) {
        this.eList = eList;
    }

    /**
     * @return the fList
     */
    public List<F> getfList() {
        return fList;
    }

    /**
     * @param fList the fList to set
     */
    public void setfList(List<F> fList) {
        this.fList = fList;
    }

    public D(List<E> eList, List<F> fList) {
        this.eList = eList;
        this.fList = fList;
    }

    @Override
    public String toString() {
        return "D{" + "eList=" + eList + ", fList=" + fList + '}';
    }
    
}
