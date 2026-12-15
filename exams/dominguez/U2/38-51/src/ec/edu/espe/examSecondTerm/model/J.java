package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

public class J {
    private final String info;

    public J(String info) {
        this.info = info;
    }

    public String getInfo() {
        return info;
    }

    @Override
    public String toString() {
        return "J(info=" + info + ")";
    }
}
