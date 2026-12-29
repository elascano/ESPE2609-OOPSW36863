package ec.edu.espe.speakerapp.model;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;


/**
 * @author Nestor Olivo, @ESPE, 404Founders
 */
public final class Connection {

    private static final String DEFAULT_URI = "mongodb+srv://hjose303:Nestor19Jose@cluster0.xnckdig.mongodb.net/";
    private static final String NAME_DB = "OOP";
    private static MongoClient client;

    public static synchronized MongoClient getClient() {
        if (client == null) {
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(resolveUri()))
                    .serverApi(ServerApi.builder().version(ServerApiVersion.V1).build())
                    .build();

            client = MongoClients.create(settings);
        }
        return client;
    }

    public static MongoDatabase getDatabase() {
        return getClient().getDatabase(NAME_DB);
    }

    public static synchronized void close() {
        if (client != null) {
            client.close();
            client = null;
        }
    }

    private static String resolveUri() {
        String envUri = System.getenv("MONGODB_URI");
        return (envUri == null || envUri.isBlank()) ? DEFAULT_URI : envUri;
    }
}