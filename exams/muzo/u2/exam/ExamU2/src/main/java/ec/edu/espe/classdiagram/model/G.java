package ec.edu.espe.classdiagram.model;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class G implements H {
    @Override
    public void show() {
        System.out.println("G implements H: show()");
    }

    public void use(J object) {
        object.show();
    }

    @Override
    public String toString() {
        return "G{}";
    }
}
