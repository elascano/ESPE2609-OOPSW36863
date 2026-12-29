
package ec.edu.espe.q3851.model;

import java.util.ArrayList;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class D extends A{
    private final int MAX_ES = 5;
    private ArrayList<F> fs;
    private E es[] = new E[MAX_ES];

    public D(ArrayList<F> fs, E[] es, ArrayList<A> as) {
        super(as);
        this.fs = fs;
        this.es = es;
    }

    

    /**
     * @return the fs
     */
    public ArrayList<F> getFs() {
        return fs;
    }

    /**
     * @param fs the fs to set
     */
    public void setFs(ArrayList<F> fs) {
        this.fs = fs;
    }

    /**
     * @return the es
     */
    public E[] getEs() {
        return es;
    }

    /**
     * @param es the es to set
     */
    public void setEs(E[] es) {
        this.es = es;
    }
    
}
