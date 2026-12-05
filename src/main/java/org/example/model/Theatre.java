package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Theatre {

    private String address;
    private City city;
    private List<Screen> screens = new ArrayList<>();

    public Theatre() {
    }

    public Theatre(String address, City city, List<Screen> screens) {
        this.address = address;
        this.city = city;
        this.screens = screens;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }
}
