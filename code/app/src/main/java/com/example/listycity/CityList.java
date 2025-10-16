package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This is a class that keeps a list of City objects.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the cities list if the city does exist
     * @param city
     *  This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a list of cities sorted by their name
     * @return
     *  Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if the city exists in the list.
     * @param city the city to check.
     * @return true if the city exists, false otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list.
     * @param city the city to remove.
     * @throws NoSuchElementException if the city is not in the list.
     */
    public void delete(City city) {
        if (!cities.remove(city)) {
            throw new NoSuchElementException("City not found " + city.getCityName());
        }
    }

    /**
     * Returns the number of cities in the list.
     * @return number of cities.
     */
    public int countCities() {
        return cities.size();
    }
}
