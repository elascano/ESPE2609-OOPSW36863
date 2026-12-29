
package ec.edu.espe.q3851.model;

import java.util.ArrayList;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class B extends A{

    public B(ArrayList<H> gs, ArrayList<A> as) {
        super(as);
        this.gs = gs;
    }
    
    
    private ArrayList<H> gs;

    /**
     * @return the gs
     */
    public ArrayList<H> getGs() {
        return gs;
    }

    /**
     * @param gs the gs to set
     */
    public void setGs(ArrayList<H> gs) {
        this.gs = gs;
    }
    
    
}
