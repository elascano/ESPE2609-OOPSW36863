package ec.edu.espe.bicyclesapp.model;

import java.util.List;
import java.util.Optional;

public interface BicycleRepository {
    void insert(Bicycle bicycle);
    List<Bicycle> findAll();
    Optional<Bicycle> findById(int id);
    boolean deleteById(int id, double expectedPrice);
}
