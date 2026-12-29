
package ec.edu.espe.speakerapp.controller;

import ec.edu.espe.speakerapp.model.Speaker;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public interface Operation {
    public void create(Speaker speaker);
    public void delete(int id);
    public void findId(int id);
}
