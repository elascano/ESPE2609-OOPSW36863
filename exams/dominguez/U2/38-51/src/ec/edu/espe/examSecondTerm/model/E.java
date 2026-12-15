package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

public class E {
    private final String code;

    public E(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return "E(code=" + code + ")";
    }
}
