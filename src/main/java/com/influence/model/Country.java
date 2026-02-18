package com.influence.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "countries")
public class Country {

    @Id
    private String id;
    private String name;
    private String region;

    // ✅ constructeur vide (OBLIGATOIRE pour Mongo)
    public Country() {
    }

    // ✅ constructeur utilisé par DataInitializer
    public Country(String id, String name, String region) {
        this.id = id;
        this.name = name;
        this.region = region;
    }

    // getters / setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
}
