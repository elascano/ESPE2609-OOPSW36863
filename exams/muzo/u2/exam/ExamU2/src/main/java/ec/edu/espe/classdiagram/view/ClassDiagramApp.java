package ec.edu.espe.classdiagram.view;

import ec.edu.espe.classdiagram.model.*;
/**
 *
 * @author Lesly Muzo, @ESPE
 */

public class ClassDiagramApp {

    public static void main(String[] args) {

        A a = new A();
        G g = new G();
        B b = new B(g);
        C c = new C();
        D d = new D();
        E e = new E();
        J j = new J();

        a.addPart(b);
        a.addPart(c);
        a.addPart(d);

        c.addE(e);
        d.addE(e);

        F f = d.createF();

        H h = g;

        System.out.println("CLASS DIAGRAM");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        System.out.println(j);

        h.show();
        g.use(j);
    }
}