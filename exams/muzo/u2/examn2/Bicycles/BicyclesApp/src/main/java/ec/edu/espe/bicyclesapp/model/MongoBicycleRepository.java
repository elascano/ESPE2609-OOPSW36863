package ec.edu.espe.bicyclesapp.model;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;
import com.mongodb.MongoWriteException;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import org.bson.Document;

public class MongoBicycleRepository implements BicycleRepository, AutoCloseable {
    private final MongoClient client;
    private final MongoCollection<Document> collection;

    public MongoBicycleRepository(String uri) {
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(uri))
                .applyToClusterSettings(b -> b.serverSelectionTimeout(8, TimeUnit.SECONDS))
                .build();
        client = MongoClients.create(settings);
        collection = client.getDatabase("ACME").getCollection("bicycles");
    }

    public void initialize() {
        client.getDatabase("ACME").runCommand(new Document("ping", 1));
        collection.createIndex(Indexes.ascending("id"), new IndexOptions().unique(true));
    }

    @Override
    public void insert(Bicycle bicycle) {
        Document document = new Document("id", bicycle.getId())
                .append("name", bicycle.getName())
                .append("price", bicycle.getPrice())
                .append("finalPrice", bicycle.getFinalPrice());
        try {
            collection.insertOne(document);
        } catch (MongoWriteException ex) {
            if (ex.getError().getCode() == 11000) {
                throw new IllegalArgumentException("This bicycle ID already exists.");
            }
            throw ex;
        }
    }

    @Override
    public List<Bicycle> findAll() {
        List<Bicycle> bicycles = new ArrayList<>();
        for (Document document : collection.find()
                .projection(Projections.include("id", "name", "price"))
                .sort(Sorts.ascending("id"))) {
            bicycles.add(toBicycle(document));
        }
        return bicycles;
    }

    @Override
    public Optional<Bicycle> findById(int id) {
        Document document = collection.find(Filters.eq("id", id))
                .projection(Projections.include("id", "name", "price")).first();
        return Optional.ofNullable(document).map(this::toBicycle);
    }

    @Override
    public boolean deleteById(int id, double expectedPrice) {
        return collection.deleteOne(Filters.and(Filters.eq("id", id),
                Filters.eq("price", expectedPrice))).getDeletedCount() == 1;
    }

    private Bicycle toBicycle(Document document) {
        return new Bicycle(((Number) document.get("id")).intValue(),
                document.getString("name"), ((Number) document.get("price")).doubleValue());
    }

    @Override
    public void close() { client.close(); }
}
