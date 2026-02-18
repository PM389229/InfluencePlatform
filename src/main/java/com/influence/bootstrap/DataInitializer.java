package com.influence.bootstrap;

import com.influence.model.Country;
import com.influence.model.KeywordOccurrence;
import com.influence.repository.CountryRepository;
import com.influence.repository.KeywordOccurrenceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final CountryRepository countryRepository;
    private final KeywordOccurrenceRepository occurrenceRepository;

    public DataInitializer(CountryRepository countryRepository,
                           KeywordOccurrenceRepository occurrenceRepository) {
        this.countryRepository = countryRepository;
        this.occurrenceRepository = occurrenceRepository;
    }

    @Override
    public void run(String... args) {

        // Seed countries only if empty
        if (countryRepository.count() == 0) {
            log.info("Seeding countries...");
            countryRepository.saveAll(List.of(
                    new Country("US", "United States", "North America"),
                    new Country("FR", "France", "Europe"),
                    new Country("JP", "Japan", "Asia")
            ));
        } else {
            log.info("Countries already present, skipping seed.");
        }

        // Seed occurrences only if empty
        if (occurrenceRepository.count() == 0) {
            log.info("Seeding keyword occurrences...");
            occurrenceRepository.saveAll(List.of(
                    new KeywordOccurrence(
                            null, "streetwear", "US",
                            LocalDate.of(2018, 1, 10), 1200, "twitter"
                    ),
                    new KeywordOccurrence(
                            null, "streetwear", "FR",
                            LocalDate.of(2019, 2, 5), 850, "twitter"
                    ),
                    new KeywordOccurrence(
                            null, "streetwear", "JP",
                            LocalDate.of(2019, 7, 1), 640, "twitter"
                    )
            ));
        } else {
            log.info("Keyword occurrences already present, skipping seed.");
        }
    }
}
