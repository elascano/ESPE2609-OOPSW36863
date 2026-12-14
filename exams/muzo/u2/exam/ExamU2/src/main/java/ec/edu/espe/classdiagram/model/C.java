package ec.edu.espe.classdiagram.model;

import java.util.ArrayList;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class C extends A {

    private ArrayList<E> elements = new ArrayList<>();

    public void addE(E e) {
        if (e != null && !elements.contains(e)) {
            e.attachC(this);
            elements.add(e);
        }
    }

    @Override
    public String toString() {
        return "C: " + elements.size() + " E objects";
    }
}