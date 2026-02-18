package com.influence.controller;

import com.influence.model.InfluenceScore;
import com.influence.service.InfluenceAnalysisService;
import com.influence.model.CountryInfluenceRanking;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/influence")
public class InfluenceController {

    private final InfluenceAnalysisService service;

    public InfluenceController(InfluenceAnalysisService service) {
        this.service = service;
    }

    /**
     * Influence entre deux pays
     * /api/influence?keyword=streetwear&from=US&to=FR
     */
    @GetMapping
    public InfluenceScore compute(
            @RequestParam String keyword,
            @RequestParam String from,
            @RequestParam String to) {

        return service.compute(keyword, from, to);
    }

    /**
     * Influence globale pour un mot-clé
     * /api/influence/global/{keyword}
     *
     * Optionnel: persist=true pour enregistrer en base
     * Exemple:
     * - /api/influence/global/streetwear
     * - /api/influence/global/streetwear?persist=true
     */
    @GetMapping("/global/{keyword}")
    public List<InfluenceScore> global(
            @PathVariable String keyword,
            @RequestParam(defaultValue = "false") boolean persist
    ) {
        return service.computeGlobal(keyword, persist);
    }

    /**
     * Classement des pays pour un mot-clé
     * /api/influence/ranking/{keyword}
     */
    @GetMapping("/ranking/{keyword}")
    public List<CountryInfluenceRanking> ranking(@PathVariable String keyword) {
        return service.rankCountries(keyword);
    }

}
