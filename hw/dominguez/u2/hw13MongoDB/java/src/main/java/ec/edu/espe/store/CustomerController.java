package ec.edu.espe.store;

import java.util.List;
import java.util.Map;

import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/OOPStore/customer")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    // Get all Customers
    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<Customer> customers = repository.findAll();
            return ResponseEntity.ok(customers);
        } catch (Exception e) {
            return error(HttpStatus.INTERNAL_SERVER_ERROR, e);
        }
    }

    // Create a Customer
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Customer body) {
        try {
            body.setMongoId(null); // que MongoDB genere el _id
            Customer saved = repository.save(body);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return error(HttpStatus.BAD_REQUEST, e);
        }
    }

    // Update a Customer (solo cambia los campos enviados, como findByIdAndUpdate)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody Customer body) {
        if (!ObjectId.isValid(id)) {
            return error(HttpStatus.BAD_REQUEST, "Invalid customer id");
        }
        try {
            return repository.findById(id).map(existing -> {
                if (body.getCustomerId() != null) existing.setCustomerId(body.getCustomerId());
                if (body.getName() != null) existing.setName(body.getName());
                if (body.getAge() != null) existing.setAge(body.getAge());
                if (body.getMoneySpent() != null) existing.setMoneySpent(body.getMoneySpent());
                return ResponseEntity.ok((Object) repository.save(existing));
            }).orElseGet(() -> error(HttpStatus.NOT_FOUND, "Customer not found"));
        } catch (Exception e) {
            return error(HttpStatus.BAD_REQUEST, e);
        }
    }

    // Delete a Customer
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        if (!ObjectId.isValid(id)) {
            return error(HttpStatus.BAD_REQUEST, "Invalid customer id");
        }
        try {
            if (!repository.existsById(id)) {
                return error(HttpStatus.NOT_FOUND, "Customer not found");
            }
            repository.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Customer deleted"));
        } catch (Exception e) {
            return error(HttpStatus.INTERNAL_SERVER_ERROR, e);
        }
    }

    private ResponseEntity<Object> error(HttpStatus status, Exception e) {
        return error(status, e.getMessage());
    }

    private ResponseEntity<Object> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("message", String.valueOf(message)));
    }
}
