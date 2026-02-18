package com.influence.controller;

import com.influence.model.Keyword;
import com.influence.repository.KeywordRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keywords")
public class KeywordController {

    private final KeywordRepository repository;

    public KeywordController(KeywordRepository repository) {
        this.repository = repository;
    }

    /**
     * GET /api/keywords
     * Liste tous les mots-clés
     */
    @GetMapping
    public List<Keyword> getAll() {
        return repository.findAll();
    }

    /**
     * POST /api/keywords
     * Ajoute un mot-clé / tendance
     */
    @PostMapping
    public Keyword create(@RequestBody Keyword keyword) {
        return repository.save(keyword);
    }

    /**
     * GET /api/keywords/{id}
     * Récupère un mot-clé par son nom
     */
    @GetMapping("/{id}")
    public Keyword getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * DELETE /api/keywords/{id}
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
    }
}
