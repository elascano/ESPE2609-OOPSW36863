package ec.edu.espe.bicyclesapp.controller;

import ec.edu.espe.bicyclesapp.model.Bicycle;
import ec.edu.espe.bicyclesapp.model.BicycleRepository;
import java.util.List;

public class BicycleController {
    private final BicycleRepository repository;

    public BicycleController(BicycleRepository repository) {
        this.repository = repository;
    }

    public Bicycle create(int id, String name, double price) {
        Bicycle bicycle = new Bicycle(id, name, price);
        repository.insert(bicycle);
        return bicycle;
    }

    public List<Bicycle> listAll() {
        return repository.findAll();
    }

    public boolean delete(int id, double threshold) {
        if (id <= 0 || !Double.isFinite(threshold) || threshold <= 0) {
            throw new IllegalArgumentException("Enter a valid ID and positive threshold.");
        }
        Bicycle bicycle = repository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Bicycle not found."));
        if (bicycle.getFinalPrice() >= threshold) {
            throw new IllegalArgumentException("Deletion denied: final price is at or above the threshold.");
        }
        return repository.deleteById(id, bicycle.getPrice());
    }
}
