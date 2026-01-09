package com.example.proiect;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Movie implements Serializable {
    @SerializedName("rank")
    private int rank;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("image")
    private String imageUrl;

    @SerializedName("year")
    private int year;

    @SerializedName("rating")
    private String rating;

    // Getters
    public String getTitle() { return title; }
    
    // Alias pentru descriere (folosit in DetailsActivity)
    public String getOverview() { return description; }
    
    public String getDescription() { return description; }
    
    // Alias pentru imagine (folosit in Adapter si DetailsActivity)
    public String getFullPosterPath() { return imageUrl; }
    
    public String getImageUrl() { return imageUrl; }
    
    public int getYear() { return year; }
    
    // Adaugat getReleaseDate() pentru a repara eroarea din MovieAdapter
    // Deoarece API-ul furnizeaza anul ca int, il convertim in String
    public String getReleaseDate() { 
        return String.valueOf(year); 
    }
    
    public String getRating() { return rating; }
}
