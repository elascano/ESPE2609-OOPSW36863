
package ec.edu.espe.speakerapp.controller;

import ec.edu.espe.speakerapp.model.Speaker;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public interface OperationSpeaker {
    public void createSpeaker(Speaker speaker);
    public void deleteSpeaker(int idSpeaker);
    public void findSpeakerById(int idSpeaker);
}
