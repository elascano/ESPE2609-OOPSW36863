
package ec.edu.espe.mavenproject1;

import java.util.ArrayList;

/**
 *
 * @author LABS-ESPE
 */
public class B extends A{
    private ArrayList<H> h;
    public B(A[] a) {
        super(a);
    }

    public B(ArrayList<H> h, A[] a) {
        super(a);
        this.h = h;
    }

    public B(ArrayList<H> h) {
        this.h = h;
    }
    
    
    
}
