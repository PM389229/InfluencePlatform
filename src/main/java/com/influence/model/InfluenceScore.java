package com.influence.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "influence_scores")
@CompoundIndex(
        name = "uniq_keyword_from_to",
        def = "{'keyword': 1, 'fromCountry': 1, 'toCountry': 1}",
        unique = true,
        background = true
)
public class InfluenceScore {

    @Id
    private String id;

    @Indexed
    private String fromCountry;

    @Indexed
    private String toCountry;

    @Indexed
    private String keyword;

    private long delayInDays;

    private double score;
}
