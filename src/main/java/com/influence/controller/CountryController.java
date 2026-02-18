package com.influence.controller;

import com.influence.model.Country;
import com.influence.repository.CountryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryRepository repository;

    public CountryController(CountryRepository repository) {
        this.repository = repository;
    }

    /**
     * GET /api/countries
     * Liste tous les pays
     */
    @GetMapping
    public List<Country> getAll() {
        return repository.findAll();
    }

    /**
     * POST /api/countries
     * Ajoute un pays
     */
    @PostMapping
    public Country create(@RequestBody Country country) {
        return repository.save(country);
    }

    /**
     * GET /api/countries/{id}
     * Récupère un pays par code (FR, US...)
     */
    @GetMapping("/{id}")
    public Country getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * DELETE /api/countries/{id}
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
    }
}
