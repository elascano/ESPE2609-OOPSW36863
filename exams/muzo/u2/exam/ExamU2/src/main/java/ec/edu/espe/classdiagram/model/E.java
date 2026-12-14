package ec.edu.espe.classdiagram.model;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class E {
    private final List<C> ownersC = new ArrayList<>();
    private final List<D> ownersD = new ArrayList<>();

    void attachC(C owner) {
        if (ownersC.size() >= 3) {
            throw new IllegalArgumentException("An E can be shared by at most 3 C objects");
        }
        ownersC.add(owner);
    }

    void attachD(D owner) {
        if (ownersD.size() >= 4) {
            throw new IllegalArgumentException("An E can be shared by at most 4 D objects");
        }
        ownersD.add(owner);
    }

    @Override
    public String toString() {
        return "E{C owners=" + ownersC.size() + ", D owners=" + ownersD.size() + "}";
    }
}
