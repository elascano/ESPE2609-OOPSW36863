package model;

import java.sql.*;

public class CountryRepository {
    private final String url;
    public CountryRepository(String url) { this.url = url; }

    public Country findById(String id) throws SQLException {
        String query = "SELECT id, name, area_km2 FROM countries WHERE id = ?";
        try (Connection c = DriverManager.getConnection(url);
             PreparedStatement ps = c.prepareStatement(query)) {
            ps.setString(1, id);
            try (ResultSet r = ps.executeQuery()) {
                if (!r.next()) return null;
                return new Country(r.getString("id"), r.getString("name"), r.getDouble("area_km2"));
            }
        }
    }
}
