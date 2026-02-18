package com.influence.repository;

import com.influence.model.InfluenceScore;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface InfluenceScoreRepository extends MongoRepository<InfluenceScore, String> {

    Optional<InfluenceScore> findByKeywordAndFromCountryAndToCountry(
            String keyword,
            String fromCountry,
            String toCountry
    );

    boolean existsByKeywordAndFromCountryAndToCountry(
            String keyword,
            String fromCountry,
            String toCountry
    );

    List<InfluenceScore> findAllByKeyword(String keyword);

    List<InfluenceScore> findAllByFromCountryAndToCountry(String fromCountry, String toCountry);
}
