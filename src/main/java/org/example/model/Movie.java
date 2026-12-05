package org.example.model;

public class Movie {

    private String name;
    private String language;
    private String genre;
    private int durationInMinutes;
    private double rating;

    public Movie() {
    }

    public Movie(String name, String language, String genre, int durationInMinutes, double rating) {
        this.name = name;
        this.language = language;
        this.genre = genre;
        this.durationInMinutes = durationInMinutes;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
