package ec.edu.espe.classdiagram.model;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class F {

    private D owner;

    F(D owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "F belongs to D";
    }
}