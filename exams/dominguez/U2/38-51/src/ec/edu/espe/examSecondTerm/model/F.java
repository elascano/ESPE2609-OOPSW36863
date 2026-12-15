package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

public class F {
    private final String label;

    public F(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return "F(label=" + label + ")";
    }
}
