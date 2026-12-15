package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class D extends A {
    public static final int MAX_AGGREGATED_E = 4;
    private final List<F> composedF = new ArrayList<>();
    private final List<E> aggregatedE = new ArrayList<>();

    public D(String name) {
        super(name);
    }

    public F addComposedF(String label) {
        F f = new F(label);
        composedF.add(f);
        return f;
    }

    public List<F> getComposedF() {
        return Collections.unmodifiableList(composedF);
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
        return "D(name=" + getName() + ", composedF=" + composedF.size() + ", aggregatedE=" + aggregatedE.size() + ")";
    }
}
