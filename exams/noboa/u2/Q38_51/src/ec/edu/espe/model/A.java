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
public class A {
    private int id;
    private List<A> children;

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
     * @return the children
     */
    public List<A> getChildren() {
        return children;
    }

    /**
     * @param children the children to set
     */
    public void setChildren(List<A> children) {
        this.children = children;
    }

    public A(int id, List<A> children) {
        this.id = id;
        this.children = children;
    }

    @Override
    public String toString() {
        return "A{" + "id=" + id + ", children=" + children + '}';
    }
    
}
