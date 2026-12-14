package ec.edu.espe.classdiagram.model;

import java.util.ArrayList;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class D extends A {

    private ArrayList<E> elements = new ArrayList<>();
    private ArrayList<F> parts = new ArrayList<>();

    public void addE(E e) {
        if (e != null && elements.size() < 5
                && !elements.contains(e)) {
            e.attachD(this);
            elements.add(e);
        }
    }

    public F createF() {
        F f = new F(this);
        parts.add(f);
        return f;
    }

    @Override
    public String toString() {
        return "D: " + elements.size() + " E objects, "
                + parts.size() + " F objects";
    }
}