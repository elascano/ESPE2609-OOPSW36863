/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.controller;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import ec.edu.espe.employees.database.MongoConnection;
import ec.edu.espe.employees.model.Employee;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;
/**
 *
 * @author LABS-ESPE
 */
public class TreeController implement Crud<Tree>{
    private final MongoCollection<Document> collection;

    public EmployeeController() {
        this.collection = MongoConnection.getDatabase().getCollection("tree");
}

@Override
    public void create(Tree tree) {
        if (collection.find(eq("id", tree.getId())).first() != null) {
            throw new IllegalArgumentException("An tree with that ID number already exists");
        }
        collection.insertOne(employee.toDocument());
    }

@Override
    public List<Tree> findAll() {
        List<Tree> trees = new ArrayList<>();
        for (Document document : collection.find()) {
            tree.add(Employee.fromDocument(document));
        }
        return trees;
    }
@Override
    public Tree findById(String idNumber) {
        Document document = collection.find(eq("idNumber", idNumber)).first();
        return document != null ? Tree.fromDocument(document) : null;
    }

    @Override
    public void update(Tree trees) {
        UpdateResult result = collection.updateOne(
                eq("idNumber", tree.getIdNumber()),
                new Document("$set", employee.toDocument()));
        if (result.getMatchedCount() == 0) {
            throw new IllegalArgumentException("Tree not found");
        }
    }

    @Override
    public void delete(String idNumber) {
        DeleteResult result = collection.deleteOne(eq("idNumber", idNumber));
        if (result.getDeletedCount() == 0) {
            throw new IllegalArgumentException("Tree not found");
        }
    }