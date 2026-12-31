package ec.edu.espe.speakerapp.controller;

import com.mongodb.MongoException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import ec.edu.espe.speakerapp.model.ConnectionDB;
import ec.edu.espe.speakerapp.model.Speaker;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.bson.Document;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public class SpeakerController implements OperationSpeaker {

    private static final String COLLECTION_NAME = "Speakers";
    private Speaker lastFoundSpeaker;

    private MongoCollection<Document> getCollection() {
        return ConnectionDB.getDatabase().getCollection(COLLECTION_NAME);
    }

    @Override
    public void createSpeaker(Speaker speaker) {
        if (speaker == null) {
            throw new IllegalArgumentException("Speaker don't null");
        }
        try {
            Document doc = toDocument(speaker);
            getCollection().insertOne(doc);
        } catch (MongoException e) {
            throw new IllegalStateException("Error saving speaker in MongoDB", e);
        }
    }

    @Override
    public void deleteSpeaker(int idSpeaker) {
        try {
            getCollection().deleteOne(Filters.eq("id", idSpeaker));
        } catch (MongoException e) {
            throw new IllegalStateException("Error deleting speaker with id: " + idSpeaker, e);
        }
    }

    @Override
    public void findSpeakerById(int idSpeaker) {
        lastFoundSpeaker = findSpeakerOptional(idSpeaker).orElse(null);
    }

    public Optional<Speaker> findSpeakerOptional(int idSpeaker) {
        try {
            Document found = getCollection()
                    .find(Filters.eq("id", idSpeaker))
                    .first();
            return Optional.ofNullable(found).map(this::toSpeaker);
        } catch (MongoException e) {
            throw new IllegalStateException("Error finding speaker with id: " + idSpeaker, e);
        }
    }

    public Speaker getLastFoundSpeaker() {
        return lastFoundSpeaker;
    }

    public List<Speaker> findAllSpeakers() {
        List<Speaker> speakers = new ArrayList<>();
        try {
            for (Document doc : getCollection().find()) {
                speakers.add(toSpeaker(doc));
            }
            return speakers;
        } catch (MongoException e) {
            throw new IllegalStateException("Error loading speakers", e);
        }
    }

    public float computeSubtotal(int idSpeaker, int amountProduct) {
        if (amountProduct <= 0) {
            return 0f;
        }
        return findSpeakerOptional(idSpeaker)
                .map(speaker -> speaker.getPrice() * amountProduct)
                .orElse(0f);
    }

    private Document toDocument(Speaker speaker) {
        return new Document("id", speaker.getId())
                .append("name", speaker.getName())
                .append("model", speaker.getModel())
                .append("price", speaker.getPrice())
                .append("bluetooth", speaker.isBluetooth());
    }

    private Speaker toSpeaker(Document doc) {
        int id = doc.getInteger("id", 0);
        String name = doc.getString("name");
        String model = doc.getString("model");
        Number price = doc.get("price", Number.class);
        boolean bluetooth = doc.getBoolean("bluetooth", false);

        Speaker speaker = new Speaker();
        speaker.setId(id);
        speaker.setName(name);
        speaker.setModel(model);
        speaker.setPrice(price != null ? price.floatValue() : 0f);
        speaker.setBluetooth(bluetooth);
        return speaker;
    }
}