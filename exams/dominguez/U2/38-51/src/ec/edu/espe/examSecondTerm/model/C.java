package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class C extends A {
    public static final int MAX_AGGREGATED_E = 3;
    private final List<E> aggregatedE = new ArrayList<>();

    public C(String name) {
        super(name);
    }

    public boolean addE(E e) {
        if (e == null || aggregatedE.size() >= MAX_AGGREGATED_E) {
            return false;
        }
        return aggregatedE.add(e);
    }

    public List<E> getAggregatedE() {
        return Collections.unmodifiableList(aggregatedE);
    }

    @Override
    public String describe() {
        return "C(name=" + getName() + ", aggregatedE=" + aggregatedE.size() + "/" + MAX_AGGREGATED_E + ")";
    }
}
