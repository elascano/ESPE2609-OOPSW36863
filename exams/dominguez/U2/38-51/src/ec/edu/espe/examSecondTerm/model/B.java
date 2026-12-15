package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class B extends A {
    private final List<H> associatedH = new ArrayList<>();

    public B(String name) {
        super(name);
    }

    public void linkH(H h) {
        if (h != null && !associatedH.contains(h)) {
            associatedH.add(h);
        }
    }

    public List<H> getAssociatedH() {
        return Collections.unmodifiableList(associatedH);
    }

    @Override
    public String describe() {
        return "B(name=" + getName() + ", associatedH=" + associatedH.size() + ")";
    }
}
