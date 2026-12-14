package ec.edu.espe.bicyclesapp.view;

import ec.edu.espe.bicyclesapp.controller.BicycleController;
import ec.edu.espe.bicyclesapp.model.MongoBicycleRepository;
import javax.swing.*;

public class BicycleApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BicycleApp::start);
    }

    private static void start() {
        String uri = System.getenv("MONGODB_URI");
        if (uri == null || uri.isBlank()) {
            JPasswordField field = new JPasswordField(35);
            int result = JOptionPane.showConfirmDialog(null, field,
                    "MongoDB Atlas connection URI", JOptionPane.OK_CANCEL_OPTION);
            if (result != JOptionPane.OK_OPTION) return;
            uri = new String(field.getPassword()).trim();
        }
        if (!uri.startsWith("mongodb+srv://") && !uri.startsWith("mongodb://")) {
            JOptionPane.showMessageDialog(null, "Enter a valid MongoDB connection URI.");
            return;
        }
        MongoBicycleRepository repository;
        try {
            repository = new MongoBicycleRepository(uri);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Invalid MongoDB connection settings.");
            return;
        }
        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() {
                repository.initialize();
                return null;
            }
            @Override protected void done() {
                try {
                    get();
                    FrmBicycles frame = new FrmBicycles(new BicycleController(repository));
                    frame.addWindowListener(new java.awt.event.WindowAdapter() {
                        @Override public void windowClosed(java.awt.event.WindowEvent e) {
                            repository.close();
                        }
                    });
                    frame.setVisible(true);
                } catch (Exception ex) {
                    repository.close();
                    JOptionPane.showMessageDialog(null,
                            " not connect to MongoDB.");
                }
            }
        }.execute();
    }
}
