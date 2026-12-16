package ec.edu.espe.acmecomputers.controller;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 *
 * @author Brain Training, @ESPE
 */
public class MongoConnection implements AutoCloseable {

    private static final String URI = "mongodb+srv://msdominguez1_db_user:Mateo2764@cluster0.xoxdfsg.mongodb.net/";
    private static final String DATABASE = "acme";
    private static final String COLLECTION = "computers";

    private final MongoClient client;
    private final MongoDatabase database;

    public MongoConnection() {
        this.client = MongoClients.create(URI);
        this.database = client.getDatabase(DATABASE);
    }

    public MongoCollection<Document> getCollection() {
        return database.getCollection(COLLECTION);
    }

    @Override
    public void close() {
        client.close();
    }
}