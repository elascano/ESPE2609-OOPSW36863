package ec.edu.espe.bicyclesapp.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Bicycle {
    private final int id;
    private final String name;
    private final double price;
    private final double finalPrice;
    private static final BigDecimal TAX_RATE = new BigDecimal("1.15");

    public Bicycle(int id, String name, double price) {
        if (id <= 0 || name == null || name.isBlank()) {
            throw new IllegalArgumentException(" ID and a name.");
        }
        if (!Double.isFinite(price) || price <= 0 || price > 1000000) {
            throw new IllegalArgumentException("Price must be between 0 and 1,000,000.");
        }
        this.id = id;
        this.name = name.trim();
        this.price = BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP).doubleValue();
        if (this.price <= 0) throw new IllegalArgumentException("Minimum price is $0.01.");
        this.finalPrice = calculateFinalPrice();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getFinalPrice() { return finalPrice; }

    private double calculateFinalPrice() {
        return BigDecimal.valueOf(price).multiply(TAX_RATE)
                .setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
