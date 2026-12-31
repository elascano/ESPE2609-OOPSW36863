package ec.edu.espe.speakerapp.model;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class ConnectionDB {

    private static MongoClient client;
    private static final String DEFAULT_URI = "mongodb+srv://hjose303:Nestor19Jose@cluster0.xnckdig.mongodb.net/";
    private static final String NAME_DATA_BASE = "OOP";

    public ConnectionDB() {
    }

    public static synchronized MongoClient getClient() {
        if (client == null) {
            String uri = System.getenv("MONGODB_URI");
            if (uri == null || uri.isBlank()) {
                uri = DEFAULT_URI;
            }
            client = MongoClients.create(uri);
        }
        return client;
    }

    public static MongoDatabase getDatabase() {
        return getClient().getDatabase(NAME_DATA_BASE);
    }

    public static synchronized void close() {
        if (client != null) {
            client.close();
            client = null;
        }
    }
}