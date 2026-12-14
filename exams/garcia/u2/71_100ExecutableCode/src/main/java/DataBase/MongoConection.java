/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataBase;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
/**
 *
 * @author LABS-ESPE
 */
public class MongoConection {
    private static final String MONGO_URI = "mongodb+srv://jagarcia31_db_user:<db_password>@store.6hiukqd.mongodb.net/";
    private static final String DATABASE_NAME = "trees";
    
    private static MongoClient client;

    private MongoConnection() {
        
    }
    
    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(MONGO_URI);
        }
        return client.getDatabase(DATABASE_NAME);
    }
}
