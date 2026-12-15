package ec.edu.espe.acmecomputers.controller;

import ec.edu.espe.acmecomputers.model.Computer;
import java.util.List;

/**
 * @author Brain Training, @ESPE
 */
public class ComputerController {

    private final ComputerRepository repository;

    public ComputerController(ComputerRepository repository) {
        this.repository = repository;
    }

    public void create(Computer computer) {
        validate(computer);
        if (repository.findById(computer.getId()) != null) {
            throw new IllegalArgumentException("Id " + computer.getId() + " already exists.");
        }
        repository.insert(computer);
    }

    public Computer findById(int id) {
        return repository.findById(id);
    }

    public List<Computer> findAll() {
        return repository.findAll();
    }

    public void update(Computer computer) {
        validate(computer);
        if (!repository.update(computer)) {
            throw new IllegalArgumentException("Id " + computer.getId() + " does not exist.");
        }
    }

    public void delete(int id) {
        if (!repository.delete(id)) {
            throw new IllegalArgumentException("Id " + id + " does not exist.");
        }
    }

    private void validate(Computer computer) {
        if (computer.getId() <= 0) {
            throw new IllegalArgumentException("Id must be greater than 0.");
        }
        if (computer.getBrand().isBlank() || computer.getModel().isBlank()) {
            throw new IllegalArgumentException("Brand and model are required.");
        }
        if (computer.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
    }
}
