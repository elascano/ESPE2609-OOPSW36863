package ec.edu.espe.classdiagram.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class A {
    private A owner;
    private final List<A> parts = new ArrayList<>();

    public void addPart(A part) {
        Objects.requireNonNull(part);
        for (A ancestor = this; ancestor != null; ancestor = ancestor.owner) {
            if (ancestor == part) {
                throw new IllegalArgumentException("Composition cycle is not allowed");
            }
        }
        if (part.owner != null) {
            throw new IllegalArgumentException("A part can have only one owner");
        }
        part.owner = this;
        parts.add(part);
    }

    public List<A> getParts() {
        return List.copyOf(parts);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{parts=" + parts.size() + "}";
    }
}
