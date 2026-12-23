package ec.edu.espe.store;
// @author Lesly Muzo
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="customer")
public class Customer {
    @Id private String id;
    private String name;
    private Integer age;
    private Double moneySpent;

    public Customer() {}
    public Customer(String name, Integer age, Double moneySpent) {
        this.name=name; this.age=age; this.moneySpent=moneySpent;
    }
    public String getId(){return id;}
    public void setId(String id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public Integer getAge(){return age;}
    public void setAge(Integer age){this.age=age;}
    public Double getMoneySpent(){return moneySpent;}
    public void setMoneySpent(Double moneySpent){this.moneySpent=moneySpent;}
}
