package com.influence.repository;

import com.influence.model.KeywordOccurrence;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface KeywordOccurrenceRepository
        extends MongoRepository<KeywordOccurrence, String> {

    List<KeywordOccurrence> findByKeywordAndCountryOrderByDateAsc(
            String keyword, String country);

    List<KeywordOccurrence> findByKeywordOrderByDateAsc(String keyword);

}
