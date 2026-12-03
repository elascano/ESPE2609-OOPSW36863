package ec.edu.espe.store;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(StoreApplication.class, args);
    }

    @Bean
    CommandLineRunner onStart(MongoTemplate mongo) {
        return args -> {
            mongo.getDb().runCommand(new org.bson.Document("ping", 1));
            System.out.println("System connected to Mateo's Database");
            System.out.println("Mateo's Computers Store Server is running on port --> 3006");
        };
    }
}
