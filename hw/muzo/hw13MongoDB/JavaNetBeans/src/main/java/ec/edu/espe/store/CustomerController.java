package ec.edu.espe.store;
// @author Lesly Muzo
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerRepository repository;
    public CustomerController(CustomerRepository repository){this.repository=repository;}

    @GetMapping public List<Customer> all(){return repository.findAll();}

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@RequestBody Customer customer){
        customer.setId(null);
        return repository.save(customer);
    }

    @GetMapping("/{id}") public Customer get(@PathVariable String id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer not found"));
    }

    @PutMapping("/{id}") public Customer update(@PathVariable String id,@RequestBody Customer data){
        Customer current=get(id);
        if(data.getName()!=null) current.setName(data.getName());
        if(data.getAge()!=null) current.setAge(data.getAge());
        if(data.getMoneySpent()!=null) current.setMoneySpent(data.getMoneySpent());
        return repository.save(current);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id){
        if(!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer not found");
        repository.deleteById(id);
    }
}
