package ec.edu.espe.bicyclesapp.view;

import ec.edu.espe.bicyclesapp.controller.BicycleController;
import ec.edu.espe.bicyclesapp.model.Bicycle;
import java.awt.*;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmBicycles extends JFrame {
    private final BicycleController controller;
    private JTable tblBicycles;
    private JButton btnListAll, btnCreate, btnDelete, btnExit;
    private JTextField txtId, txtName, txtPrice, txtThreshold;
    private JLabel lblTotal, lblStatus;
    private DefaultTableModel tableModel;

    public FrmBicycles(BicycleController controller) {
        this.controller = controller;
        initComponents();
        listBicycles();
    }

    private void initComponents() {
        setTitle("ACME - Bicycles App");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel title = new JLabel("BICYCLES - DELETE / LIST ALL", SwingConstants.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD, 20));
        main.add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Price ($)", "Final price ($)"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tblBicycles = new JTable(tableModel);
        tblBicycles.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblBicycles.setRowHeight(24);
        JScrollPane scroll = new JScrollPane(tblBicycles);
        scroll.setPreferredSize(new Dimension(660, 200));
        main.add(scroll, BorderLayout.CENTER);

        txtId = new JTextField(7);
        txtName = new JTextField(16);
        txtPrice = new JTextField(8);
        txtThreshold = new JTextField(8);
        JPanel fields = new JPanel(new GridLayout(2, 4, 8, 5));
        fields.add(new JLabel("ID:")); fields.add(txtId);
        fields.add(new JLabel("Name:")); fields.add(txtName);
        fields.add(new JLabel("Base price ($):")); fields.add(txtPrice);
        fields.add(new JLabel("Delete threshold ($):")); fields.add(txtThreshold);

        lblTotal = new JLabel("Total: 0");
        lblStatus = new JLabel("MongoDB Atlas | ACME.bicycles");
        btnListAll = new JButton("List All");
        btnCreate = new JButton("Create");
        btnDelete = new JButton("Delete");
        btnExit = new JButton("Exit");
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.add(lblTotal); actions.add(btnListAll); actions.add(btnCreate);
        actions.add(btnDelete); actions.add(btnExit);
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.add(fields, BorderLayout.NORTH);
        bottom.add(lblStatus, BorderLayout.CENTER);
        bottom.add(actions, BorderLayout.SOUTH);
        main.add(bottom, BorderLayout.SOUTH);
        setContentPane(main);

        tblBicycles.getSelectionModel().addListSelectionListener(e -> {
            int row = tblBicycles.getSelectedRow();
            if (row >= 0) txtId.setText(tableModel.getValueAt(row, 0).toString());
        });
        btnListAll.addActionListener(e -> listBicycles());
        btnCreate.addActionListener(e -> createBicycle());
        btnDelete.addActionListener(e -> deleteBicycle());
        btnExit.addActionListener(e -> dispose());
        pack();
        setLocationRelativeTo(null);
    }

    private void listBicycles() {
        runTask(controller::listAll, this::showBicycles);
    }

    private void showBicycles(List<Bicycle> bicycles) {
        tableModel.setRowCount(0);
        for (Bicycle bicycle : bicycles) {
            tableModel.addRow(new Object[]{bicycle.getId(), bicycle.getName(),
                String.format(Locale.US, "%.2f", bicycle.getPrice()),
                String.format(Locale.US, "%.2f", bicycle.getFinalPrice())});
        }
        lblTotal.setText("Total: " + bicycles.size());
        lblStatus.setText("Final price = base price + 15% | Delete only below threshold.");
    }

    private void createBicycle() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            runTask(() -> controller.create(id, name, price), bicycle -> {
                JOptionPane.showMessageDialog(this, String.format(Locale.US,
                        "Saved. Final price: $%.2f", bicycle.getFinalPrice()));
                txtId.setText(""); txtName.setText(""); txtPrice.setText("");
                listBicycles();
            });
        } catch (NumberFormatException ex) {
            showError("Enter a numeric ID and base price (use a decimal point).");
        }
    }

    private void deleteBicycle() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            double threshold = Double.parseDouble(txtThreshold.getText().trim());
            if (id <= 0 || !Double.isFinite(threshold) || threshold <= 0) {
                showError("Enter a positive ID and threshold."); return;
            }
            if (JOptionPane.showConfirmDialog(this, "Delete bicycle " + id + "?",
                    "Confirm deletion", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
            runTask(() -> controller.delete(id, threshold), deleted -> {
                if (deleted) {
                    JOptionPane.showMessageDialog(this, "Bicycle deleted.");
                    txtId.setText(""); txtThreshold.setText("");
                } else showError("Data changed. Refresh and try again.");
                listBicycles();
            });
        } catch (NumberFormatException ex) {
            showError("Enter a numeric ID and threshold.");
        }
    }

    private <T> void runTask(Callable<T> operation, Consumer<T> onSuccess) {
        setBusy(true);
        new SwingWorker<T, Void>() {
            @Override protected T doInBackground() throws Exception { return operation.call(); }
            @Override protected void done() {
                setBusy(false);
                try { onSuccess.accept(get()); }
                catch (InterruptedException ex) { Thread.currentThread().interrupt(); showError("Operation interrupted."); }
                catch (ExecutionException ex) {
                    Throwable cause = ex.getCause();
                    showError(cause instanceof IllegalArgumentException ? cause.getMessage()
                            : "MongoDB operation failed. Check connection and permissions.");
                }
            }
        }.execute();
    }

    private void setBusy(boolean busy) {
        btnListAll.setEnabled(!busy); btnCreate.setEnabled(!busy); btnDelete.setEnabled(!busy);
        btnExit.setEnabled(!busy);
        if (busy) lblStatus.setText("Working with MongoDB...");
    }

    private void showError(String message) {
        lblStatus.setText(message);
        JOptionPane.showMessageDialog(this, message, "Validation", JOptionPane.WARNING_MESSAGE);
    }
}
