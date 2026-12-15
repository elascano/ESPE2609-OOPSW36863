package ec.edu.espe.acmecomputers.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import ec.edu.espe.acmecomputers.model.Computer;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

/**
 * @author Brain Training, @ESPE
 */
public class ComputerRepository {

    private final MongoCollection<Document> collection;

    public ComputerRepository(MongoCollection<Document> collection) {
        this.collection = collection;
    }

    public void insert(Computer computer) {
        collection.insertOne(toDocument(computer));
    }

    public Computer findById(int id) {
        Document document = collection.find(Filters.eq("_id", id)).first();
        return document == null ? null : toComputer(document);
    }

    public List<Computer> findAll() {
        List<Computer> computers = new ArrayList<>();
        for (Document document : collection.find()) {
            computers.add(toComputer(document));
        }
        return computers;
    }

    public boolean update(Computer computer) {
        return collection.replaceOne(Filters.eq("_id", computer.getId()),
                toDocument(computer)).getMatchedCount() > 0;
    }

    public boolean delete(int id) {
        return collection.deleteOne(Filters.eq("_id", id)).getDeletedCount() > 0;
    }

    private Document toDocument(Computer computer) {
        return new Document("_id", computer.getId())
                .append("brand", computer.getBrand())
                .append("model", computer.getModel())
                .append("price", computer.getPrice());
    }

    private Computer toComputer(Document document) {
        return new Computer(document.getInteger("_id"), document.getString("brand"),
                document.getString("model"), document.getDouble("price"));
    }
}
