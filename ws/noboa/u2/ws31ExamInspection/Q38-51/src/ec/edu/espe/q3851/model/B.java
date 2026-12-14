/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.q3851.model;

import java.util.ArrayList;

/**
 *
 * @author Dennis Noboa, 404 Founders, @ESPE
 */
public class B extends A{
    private ArrayList<H> gs;

    @Override
    public String toString() {
        return "B{" + "gs=" + gs + '}';
    }

    public B(ArrayList<H> gs, ArrayList<A> as) {
        super(as);
        this.gs = gs;
    }

    /**
     * @return the gs
     */
    public ArrayList<H> getGs() {
        return gs;
    }

    /**
     * @param gs the gs to set
     */
    public void setGs(ArrayList<H> gs) {
        this.gs = gs;
    }
    
}
