package ec.edu.espe.bicyclesapp;

import ec.edu.espe.bicyclesapp.model.*;
import ec.edu.espe.bicyclesapp.controller.BicycleController;
import java.util.*;

public class BicycleLogicTest {
    public static void main(String[] args) {
        Map<Integer, Bicycle> records = new HashMap<>();
        BicycleRepository repository = new BicycleRepository() {
            public void insert(Bicycle b) {
                if (records.putIfAbsent(b.getId(), b) != null) throw new IllegalArgumentException("Duplicate ID");
            }
            public List<Bicycle> findAll() { return new ArrayList<>(records.values()); }
            public Optional<Bicycle> findById(int id) { return Optional.ofNullable(records.get(id)); }
            public boolean deleteById(int id, double price) {
                Bicycle b = records.get(id);
                return b != null && b.getPrice() == price && records.remove(id, b);
            }
        };
        BicycleController controller = new BicycleController(repository);
        check(controller.create(1, "Mountain Bike", 250).getFinalPrice() == 287.50);
        check(controller.create(2, "BMX Bike", 150).getFinalPrice() == 172.50);
        check(controller.listAll().size() == 2);
        rejects(() -> controller.create(1, "Duplicate", 10));
        rejects(() -> controller.create(3, "", 10));
        rejects(() -> controller.create(3, "Bike", -10));
        rejects(() -> controller.create(3, "Bike", Double.NaN));
        rejects(() -> controller.delete(1, 200));
        rejects(() -> controller.delete(1, 287.50));
        rejects(() -> controller.delete(1, -1));
        rejects(() -> controller.delete(99, 300));
        check(controller.listAll().size() == 2);
        check(controller.delete(1, 300));
        check(controller.listAll().size() == 1);
        System.out.println("14 checks passed (in-memory repository, not Atlas).");
    }
    private static void check(boolean result) {
        if (!result) throw new AssertionError("Check failed");
    }
    private static void rejects(Runnable operation) {
        try { operation.run(); } catch (IllegalArgumentException ex) { return; }
        throw new AssertionError("Expected validation error");
    }
}
