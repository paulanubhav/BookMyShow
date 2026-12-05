package org.example.model;

public class City {

    private String cityName;
    private int pincode;

    public City() {
    }

    public City(String cityName, int pincode) {
        this.cityName = cityName;
        this.pincode = pincode;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }
}
