package com.sscoders.swarna.controller;

import com.sscoders.swarna.model.Country;
import com.sscoders.swarna.service.CountryService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/country")
public class CountryController {

    Logger log = LoggerFactory.getLogger(CountryController.class);
    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @PostMapping
    public ResponseEntity<Country> addCountry(@Valid @RequestBody Country country){
        Country addedCountry = countryService.saveCountry(country);
        log.info("Country created with ID: {}", addedCountry.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(addedCountry);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Country> getCountryById(@Valid @PathVariable Integer id) {
        Country country = countryService.getCountryById(id);
        return ResponseEntity.ok(country);
    }


    @GetMapping("/all")
    public ResponseEntity<List<Country>> getCountries(){
        List<Country> allCountries = countryService.getAllCountries();
        log.info("Fetched {} countries", allCountries.size());
        return ResponseEntity.ok().body(allCountries);
    }


}
