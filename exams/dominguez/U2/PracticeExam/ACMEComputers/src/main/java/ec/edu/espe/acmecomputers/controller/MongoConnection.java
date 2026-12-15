package ec.edu.espe.acmecomputers.controller;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.bson.Document;

/**
 * Opens the connection to MongoDB Atlas. The URI is read from config.properties
 * (next to pom.xml) or from the MONGODB_URI environment variable, so the
 * password is never written in the source code.
 *
 * @author Brain Training, @ESPE
 */
public class MongoConnection implements AutoCloseable {

    private static final String CONFIG_FILE = "config.properties";

    private final MongoClient client;
    private final MongoDatabase database;
    private final String collectionName;

    public MongoConnection() {
        Properties config = loadConfig();
        String uri = config.getProperty("mongodb.uri", System.getenv("MONGODB_URI"));
        if (uri == null || uri.isBlank()) {
            throw new IllegalStateException("MongoDB URI not found. Create " + CONFIG_FILE
                    + " (see config.properties.example) or set MONGODB_URI.");
        }
        this.client = MongoClients.create(uri);
        this.database = client.getDatabase(config.getProperty("mongodb.database", "acme"));
        this.collectionName = config.getProperty("mongodb.collection", "computers");
    }

    private Properties loadConfig() {
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
        } catch (IOException ex) {
            // No file: the environment variable will be used instead.
        }
        return properties;
    }

    public MongoCollection<Document> getCollection() {
        return database.getCollection(collectionName);
    }

    @Override
    public void close() {
        client.close();
    }
}
