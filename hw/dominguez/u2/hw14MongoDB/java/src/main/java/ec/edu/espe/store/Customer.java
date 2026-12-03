package ec.edu.espe.store;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/** Equivalente al customerSchema de Mongoose (colección "customer"). */
@Document(collection = "customer")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Customer {

    @Id
    @JsonProperty("_id")
    private String mongoId;          // _id (ObjectId) generado por MongoDB

    @Field("id")
    @JsonProperty("id")
    private Double customerId;       // campo "id" del schema (Number)

    private String name;
    private Double age;
    private Double moneySpent;

    public Customer() {}

    public String getMongoId() { return mongoId; }
    public void setMongoId(String mongoId) { this.mongoId = mongoId; }

    public Double getCustomerId() { return customerId; }
    public void setCustomerId(Double customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getAge() { return age; }
    public void setAge(Double age) { this.age = age; }

    public Double getMoneySpent() { return moneySpent; }
    public void setMoneySpent(Double moneySpent) { this.moneySpent = moneySpent; }
}
