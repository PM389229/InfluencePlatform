package com.influence.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "keyword_occurrences")
public class KeywordOccurrence {

    @Id
    private String id;

    private String keyword;
    private String country;
    private LocalDate date;
    private int frequency;
    private String source;

    // ✅ constructeur vide (OBLIGATOIRE pour Mongo)
    public KeywordOccurrence() {
    }

    // ✅ constructeur utilisé par DataInitializer
    public KeywordOccurrence(String id, String keyword, String country,
                             LocalDate date, int frequency, String source) {
        this.id = id;
        this.keyword = keyword;
        this.country = country;
        this.date = date;
        this.frequency = frequency;
        this.source = source;
    }

    // getters / setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public int getFrequency() { return frequency; }
    public void setFrequency(int frequency) { this.frequency = frequency; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}
