package com.influence.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "keywords")
public class Keyword {

    @Id
    private String id;

    private String category;
    private String originCountry;
    private LocalDate firstSeenAt;
}
