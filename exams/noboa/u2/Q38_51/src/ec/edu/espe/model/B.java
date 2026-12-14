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
public class B {
    private List<H> hList;

    /**
     * @return the hList
     */
    public List<H> gethList() {
        return hList;
    }

    /**
     * @param hList the hList to set
     */
    public void sethList(List<H> hList) {
        this.hList = hList;
    }

    public B(List<H> hList) {
        this.hList = hList;
    }

    @Override
    public String toString() {
        return "B{" + "hList=" + hList + '}';
    }
    
}
