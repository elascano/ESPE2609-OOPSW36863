package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class A {
    private String name;
    private final List<A> composedParts = new ArrayList<>();

    public A(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public A addComposedPart(String partName) {
        A part = new A(partName);
        composedParts.add(part);
        return part;
    }

    public List<A> getComposedParts() {
        return Collections.unmodifiableList(composedParts);
    }

    public String describe() {
        return "A(name=" + name + ", composedParts=" + composedParts.size() + ")";
    }

    @Override
    public String toString() {
        return describe();
    }
}
