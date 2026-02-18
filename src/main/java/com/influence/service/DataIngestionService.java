package com.influence.service;

import com.influence.model.KeywordOccurrence;
import com.influence.repository.KeywordOccurrenceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DataIngestionService {

    private final KeywordOccurrenceRepository repository;

    public DataIngestionService(KeywordOccurrenceRepository repository) {
        this.repository = repository;
    }

    public void addOccurrence(String keyword, String country,
                              LocalDate date, int frequency, String source) {

        KeywordOccurrence occurrence = new KeywordOccurrence();
        occurrence.setKeyword(keyword);
        occurrence.setCountry(country);
        occurrence.setDate(date);
        occurrence.setFrequency(frequency);
        occurrence.setSource(source);

        repository.save(occurrence);
    }
}
