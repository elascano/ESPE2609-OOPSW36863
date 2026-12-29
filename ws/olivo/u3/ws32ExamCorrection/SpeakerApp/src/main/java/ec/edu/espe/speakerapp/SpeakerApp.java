package ec.edu.espe.speakerapp;

import ec.edu.espe.speakerapp.model.Connection;
import ec.edu.espe.speakerapp.view.FrmSpeaker;
import javax.swing.SwingUtilities;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class SpeakerApp {

    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Thread(Connection::close));

        SwingUtilities.invokeLater(() -> {
            FrmSpeaker frmSpeaker = new FrmSpeaker();
            frmSpeaker.setLocationRelativeTo(null);
            frmSpeaker.setVisible(true);
        });
    }
}