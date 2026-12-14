package ec.edu.espe.classdiagram.model;

import java.util.ArrayList;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class B extends A {

    private ArrayList<H> r = new ArrayList<>();

    public B(H h) {
        if (h == null) {
            throw new IllegalArgumentException("H is required");
        }
        r.add(h);
    }

    public void addH(H h) {
        if (h != null && !r.contains(h)) {
            r.add(h);
        }
    }

    public ArrayList<H> getR() {
        return new ArrayList<>(r);
    }

    @Override
    public String toString() {
        return "B: " + r.size() + " H objects";
    }
}