
package ec.edu.espe.q3851.model;

import java.util.ArrayList;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class C extends A {

    public C(ArrayList<E> es, ArrayList<A> as) {
        super(as);
        this.es = es;
    }
    
    
    private ArrayList<E> es;

    /**
     * @return the es
     */
    public ArrayList<E> getEs() {
        return es;
    }

    /**
     * @param es the es to set
     */
    public void setEs(ArrayList<E> es) {
        this.es = es;
    }
    
}
