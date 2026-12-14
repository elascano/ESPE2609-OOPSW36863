package view;

import controller.CountryController;
import model.Country;
import model.CountryRepository;
import java.awt.*;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CountryView extends JFrame {
    private final CountryController controller;
    private final JTextField id = new JTextField(10);
    private final JTextField name = output(), km = output(), ha = output();
    private final JLabel status = new JLabel("Enter a country ID, then choose Find.");
    private static JTextField output() {
        JTextField t = new JTextField(15); t.setEditable(false); return t;
    }
    public CountryView(CountryController controller) {
        super("ACME | Country lookup");
        this.controller = controller;
        JPanel body = new JPanel(new GridLayout(0, 2, 12, 10));
        body.setBorder(new EmptyBorder(18,18,14,18));
        JButton find = new JButton("Find");
        body.add(new JLabel("Country ID")); body.add(id);
        body.add(new JLabel("")); body.add(find);
        body.add(new JLabel("Country name")); body.add(name);
        body.add(new JLabel("Area (km²)")); body.add(km);
        body.add(new JLabel("Area (ha)")); body.add(ha);
        status.setBorder(new EmptyBorder(0,18,14,18));
        add(body, BorderLayout.CENTER); add(status, BorderLayout.SOUTH);
        find.addActionListener(e -> search()); getRootPane().setDefaultButton(find);
        setDefaultCloseOperation(EXIT_ON_CLOSE); pack(); setLocationRelativeTo(null);
    }
    private void search() {
        name.setText(""); km.setText(""); ha.setText("");
        try {
            Country c = controller.findById(id.getText());
            if (c == null) { status.setText("Country not found."); return; }
            DecimalFormat f = new DecimalFormat("#,##0.##",DecimalFormatSymbols.getInstance(Locale.US));
            name.setText(c.getName()); km.setText(f.format(c.getAreaKm2()));
            ha.setText(f.format(c.getAreaHectares())); status.setText("Country found.");
        } catch (IllegalArgumentException e) { status.setText(e.getMessage()); }
          catch (SQLException e) { status.setText("Could not read the countries database."); }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CountryView(new CountryController(
            new CountryRepository("jdbc:sqlite:file:countries.db?mode=ro"))).setVisible(true));
    }
}
