package ec.edu.espe.store;
// @author Lesly Muzo
import org.springframework.data.mongodb.repository.MongoRepository;
public interface CustomerRepository extends MongoRepository<Customer,String> {}
