package ec.edu.espe.speakerapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import ec.edu.espe.speakerapp.model.Connection;
import ec.edu.espe.speakerapp.model.Speaker;
import java.util.Optional;
import org.bson.Document;
import org.bson.conversions.Bson;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class SpeakerController implements Operation {

    private static final String COLLECTION_NAME = "Speakers";

    @Override
    public void create(Speaker speaker) {
        if (speaker == null) {
            throw new IllegalArgumentException("Speaker cannot be null.");
        }
        speakersCollection().insertOne(toDocument(speaker));
    }

    @Override
    public void delete(int id) {
        DeleteResult result = speakersCollection().deleteOne(idFilter(id));
        if (result.getDeletedCount() == 0) {
            throw new IllegalStateException("Speaker not found with id: " + id);
        }
    }

    @Override
    public void findId(int id) {
        if (findDocumentById(id).isEmpty()) {
            throw new IllegalStateException("Speaker not found with id: " + id);
        }
    }

    public Optional<Document> findDocumentById(int id) {
        return Optional.ofNullable(speakersCollection().find(idFilter(id)).first());
    }

    private MongoCollection<Document> speakersCollection() {
        return Connection.getDatabase().getCollection(COLLECTION_NAME);
    }

    private Bson idFilter(int id) {
        return Filters.eq("id", id);
    }

    private Document toDocument(Speaker speaker) {
        return new Document()
                .append("id", speaker.getId())
                .append("name", speaker.getName())
                .append("model",speaker.getModel())
                .append("bluetooth", speaker.isBluetooth())
                .append("price", speaker.getPrice());
    }
}