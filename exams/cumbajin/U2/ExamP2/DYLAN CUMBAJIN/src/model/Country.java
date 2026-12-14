package model;

public class Country {
    private final String id;
    private final String name;
    private final double areaKm2;
    public Country(String id, String name, double areaKm2) {
        this.id = id;
        this.name = name;
        this.areaKm2 = areaKm2;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public double getAreaKm2() { return areaKm2; }
    public double getAreaHectares() { return areaKm2 * 100.0; }
}
