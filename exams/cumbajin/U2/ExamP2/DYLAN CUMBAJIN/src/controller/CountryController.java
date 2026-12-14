package controller;

import java.sql.SQLException;
import java.util.Locale;
import model.Country;
import model.CountryRepository;

public class CountryController {
    private final CountryRepository repository;
    public CountryController(CountryRepository repository) { this.repository = repository; }
    public Country findById(String id) throws SQLException {
        String key = id.trim().toUpperCase(Locale.ROOT);
        if (key.isEmpty()) throw new IllegalArgumentException("Enter a country ID.");
        return repository.findById(key);
    }
}
