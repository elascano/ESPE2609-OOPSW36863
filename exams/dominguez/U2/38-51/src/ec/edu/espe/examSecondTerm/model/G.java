package ec.edu.espe.examSecondTerm.model;

/**
 *
 * @author Mate Dominguez,@ESPE
 */

public class G implements H {
    
    private final String name;

    public G(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String useJ(J j) {
        if (j == null) {
            return "G(" + name + ") has no J dependency.";
        }
        return "G(" + name + ") uses dependency " + j.getInfo();
    }

    @Override
    public void performAction(String context) {
        System.out.println("G[" + name + "] realizes H.performAction -> " + context);
    }

    @Override
    public String toString() {
        return "G(name=" + name + ")";
    }
}
