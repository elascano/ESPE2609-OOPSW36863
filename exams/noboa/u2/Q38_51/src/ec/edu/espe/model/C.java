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
public class C {
    private List<E> eList;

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

    public C(List<E> eList) {
        this.eList = eList;
    }

    @Override
    public String toString() {
        return "C{" + "eList=" + eList + '}';
    }
    
}
