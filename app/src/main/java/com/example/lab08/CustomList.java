package com.example.lab08;

import java.util.ArrayList;
import java.util.List;

public class CustomList {
    private final List<City> cities = new ArrayList<>();

    // existing methods you probably already have:
    public void addCity(City city) {
        // prevent exact duplicates (optional, follows lab6 convention)
        if (!cities.contains(city)) {
            cities.add(city);
        }
    }

    // ---- hasCity ----
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    // ---- delete ----
    // returns true if city was present and removed, false if not present
    public boolean delete(City city) {
        return cities.remove(city);
    }

    // ---- countCities ----
    public int countCities() {
        return cities.size();
    }

    // (Optional) getter to expose list for other tests
    public List<City> getCities() {
        return new ArrayList<>(cities);
    }

}
