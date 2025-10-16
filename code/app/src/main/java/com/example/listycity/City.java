package com.example.listycity;

/**
 * This is a class that defines a city with a name and its province.
 * <p>
 * Each City object stores the name of the city and the province it belongs to.
 * The class provides getter methods to access these attributes, implements
 * Comparable to allow sorting by city name, and overrides equals for object comparison.
 * </p>
 */
public class City implements Comparable<City>{
    private String city;
    private String province;

    /**
     * Constructs a City object with a name and province.
     *
     * @param city the name of the city
     * @param province the province of the city
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the province of the city.
     *
     * @return the province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by their names.
     *
     * @param other the other city to compare to
     * @return a negative integer, zero, or a positive integer if this city
     *         is less than, equal to, or greater than the specified city respectively.
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks whether this city is equal to another object.
     * Two cities are considered equal if their names and provinces are equal.
     *
     * @param o the object to compare with
     * @return true if the other object is a City with the same name and province, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City city = (City) o;
        return this.city.equals(city.city) && this.province.equals(city.province);
    }
}
