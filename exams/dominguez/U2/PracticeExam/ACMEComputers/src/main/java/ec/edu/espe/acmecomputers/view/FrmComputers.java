package ec.edu.espe.acmecomputers.view;

import ec.edu.espe.acmecomputers.controller.ComputerController;
import ec.edu.espe.acmecomputers.model.Computer;
import ec.edu.espe.acmecomputers.controller.ComputerRepository;
import ec.edu.espe.acmecomputers.controller.MongoConnection;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * ACME Computers: add, update, delete, search by id and list.
 *
 * @author Brain Training, @ESPE
 */
public class FrmComputers extends JFrame {

    private final ComputerController controller;
    private final JTextField txtId = new JTextField();
    private final JTextField txtBrand = new JTextField("ACME");
    private final JTextField txtModel = new JTextField();
    private final JTextField txtPrice = new JTextField();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Id", "Brand", "Model", "Price"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public FrmComputers(ComputerController controller) {
        this.controller = controller;
        buildWindow();
        showAll();
    }

    private void buildWindow() {
        setTitle("ACME Computers");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(buildFormPanel(), BorderLayout.NORTH);
        add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);
        add(buildButtonsPanel(), BorderLayout.SOUTH);
        setSize(560, 450);
        setLocationRelativeTo(null);
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Computer"));
        panel.add(new JLabel("Id:"));
        panel.add(txtId);
        panel.add(new JLabel("Brand:"));
        panel.add(txtBrand);
        panel.add(new JLabel("Model:"));
        panel.add(txtModel);
        panel.add(new JLabel("Price ($):"));
        panel.add(txtPrice);
        return panel;
    }

    private JPanel buildButtonsPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(createButton("Add", () -> addComputer()));
        panel.add(createButton("Search by id", () -> searchById()));
        panel.add(createButton("Update", () -> updateComputer()));
        panel.add(createButton("Delete", () -> deleteComputer()));
        panel.add(createButton("Show all", () -> showAll()));
        return panel;
    }

    private JButton createButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        return button;
    }

    private void addComputer() {
        try {
            controller.create(readForm());
            afterChange("Computer added.");
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    private void searchById() {
        try {
            int id = readId();
            Computer computer = controller.findById(id);
            if (computer == null) {
                showMessage("There is no computer with id " + id + ".");
                return;
            }
            fillForm(computer);
            fillTable(List.of(computer));
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    private void updateComputer() {
        try {
            controller.update(readForm());
            afterChange("Computer updated.");
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    private void deleteComputer() {
        try {
            controller.delete(readId());
            afterChange("Computer deleted.");
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    private void showAll() {
        try {
            fillTable(controller.findAll());
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    private int readId() {
        try {
            return Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Id must be a whole number.");
        }
    }

    private Computer readForm() {
        double price;
        try {
            price = Double.parseDouble(txtPrice.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Price must be a number.");
        }
        return new Computer(readId(), txtBrand.getText().trim(),
                txtModel.getText().trim(), price);
    }

    private void fillForm(Computer computer) {
        txtId.setText(String.valueOf(computer.getId()));
        txtBrand.setText(computer.getBrand());
        txtModel.setText(computer.getModel());
        txtPrice.setText(String.valueOf(computer.getPrice()));
    }

    private void fillTable(List<Computer> computers) {
        tableModel.setRowCount(0);
        for (Computer computer : computers) {
            tableModel.addRow(new Object[]{computer.getId(), computer.getBrand(),
                computer.getModel(), computer.getPrice()});
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtBrand.setText("ACME");
        txtModel.setText("");
        txtPrice.setText("");
    }

    private void afterChange(String message) {
        showAll();
        clearForm();
        showMessage(message);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "ACME Computers",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            MongoConnection connection = new MongoConnection();
            ComputerController controller
                    = new ComputerController(new ComputerRepository(connection.getCollection()));
            java.awt.EventQueue.invokeLater(() -> new FrmComputers(controller).setVisible(true));
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Cannot start",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
