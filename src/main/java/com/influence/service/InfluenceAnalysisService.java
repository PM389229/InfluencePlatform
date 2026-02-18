package com.influence.service;

import com.influence.model.CountryInfluenceRanking;
import com.influence.model.InfluenceScore;
import com.influence.model.KeywordOccurrence;
import com.influence.repository.InfluenceScoreRepository;
import com.influence.repository.KeywordOccurrenceRepository;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InfluenceAnalysisService {

    private final KeywordOccurrenceRepository occurrenceRepository;
    private final InfluenceScoreRepository scoreRepository; // gardé (peut servir ailleurs)
    private final MongoTemplate mongoTemplate;

    private static final int FREQUENCY_THRESHOLD = 500;

    public InfluenceAnalysisService(
            KeywordOccurrenceRepository occurrenceRepository,
            InfluenceScoreRepository scoreRepository,
            MongoTemplate mongoTemplate
    ) {
        this.occurrenceRepository = occurrenceRepository;
        this.scoreRepository = scoreRepository;
        this.mongoTemplate = mongoTemplate;
    }

    private LocalDate getSignificantDate(String keyword, String country) {
        return occurrenceRepository
                .findByKeywordAndCountryOrderByDateAsc(keyword, country)
                .stream()
                .filter(o -> o.getFrequency() >= FREQUENCY_THRESHOLD)
                .map(KeywordOccurrence::getDate)
                .findFirst()
                .orElse(null);
    }

    /**
     * ✅ Calcule uniquement (ne persiste pas)
     */
    public InfluenceScore compute(String keyword, String fromCountry, String toCountry) {

        LocalDate originDate = getSignificantDate(keyword, fromCountry);
        LocalDate targetDate = getSignificantDate(keyword, toCountry);

        if (originDate == null || targetDate == null) return null;

        long delay = ChronoUnit.DAYS.between(originDate, targetDate);
        if (delay <= 0) return null;

        double score = Math.exp(-delay / 180.0);

        InfluenceScore influence = new InfluenceScore();
        influence.setFromCountry(fromCountry);
        influence.setToCountry(toCountry);
        influence.setKeyword(keyword);
        influence.setDelayInDays(delay);
        influence.setScore(score);

        return influence;
    }

    /**
     * ✅ Persiste en vrai "upsert" ATOMIQUE côté MongoDB
     * -> évite les duplicate key si 2 requêtes concurrentes font un insert en même temps.
     *
     * Nécessite un index unique (recommandé) sur (keyword, fromCountry, toCountry).
     */
    public InfluenceScore saveOrUpdate(InfluenceScore computed) {
        if (computed == null) return null;

        Query q = new Query(
                Criteria.where("keyword").is(computed.getKeyword())
                        .and("fromCountry").is(computed.getFromCountry())
                        .and("toCountry").is(computed.getToCountry())
        );

        Update u = new Update()
                // mis à jour à chaque recalcul
                .set("delayInDays", computed.getDelayInDays())
                .set("score", computed.getScore())
                // fixés seulement lors de l'insertion
                .setOnInsert("keyword", computed.getKeyword())
                .setOnInsert("fromCountry", computed.getFromCountry())
                .setOnInsert("toCountry", computed.getToCountry());

        FindAndModifyOptions options = FindAndModifyOptions.options()
                .upsert(true)
                .returnNew(true);

        return mongoTemplate.findAndModify(q, u, options, InfluenceScore.class);
    }

    /**
     * ✅ Calcule toutes les paires
     * Paramètre persist = true si tu veux écrire en base, sinon non
     */
    public List<InfluenceScore> computeGlobal(String keyword, boolean persist) {

        List<KeywordOccurrence> occurrences =
                occurrenceRepository.findByKeywordOrderByDateAsc(keyword);

        List<String> countries = occurrences.stream()
                .map(KeywordOccurrence::getCountry)
                .distinct()
                .toList();

        List<InfluenceScore> results = new ArrayList<>();

        for (String from : countries) {
            for (String to : countries) {
                if (from.equals(to)) continue;

                InfluenceScore computed = compute(keyword, from, to);
                if (computed == null) continue;

                results.add(persist ? saveOrUpdate(computed) : computed);
            }
        }

        return results;
    }

    /**
     * ✅ Ranking sans écrire en base (par défaut)
     */
    public List<CountryInfluenceRanking> rankCountries(String keyword) {

        List<InfluenceScore> scores = computeGlobal(keyword, false);

        return scores.stream()
                .collect(Collectors.groupingBy(
                        InfluenceScore::getFromCountry,
                        Collectors.summingDouble(InfluenceScore::getScore)
                ))
                .entrySet()
                .stream()
                .map(e -> new CountryInfluenceRanking(e.getKey(), e.getValue()))
                .sorted((a, b) -> Double.compare(b.totalScore(), a.totalScore()))
                .toList();
    }
}
