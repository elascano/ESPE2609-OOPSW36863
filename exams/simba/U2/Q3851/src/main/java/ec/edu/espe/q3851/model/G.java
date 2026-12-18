package ec.edu.espe.q3851.model;

/**
 *
 * @author Danilo Simba, @ESPE
 */
public class G implements H{

    @Override
    public void m(J j) {
        System.out.println("teh method m is reciving a J "); 
    }

    @Override
    public J m() {
        return new J();
    }
    
    
}
