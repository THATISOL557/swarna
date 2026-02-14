package com.sscoders.swarna.service;

import com.sscoders.swarna.exceptionHnadling.CountryNotFoundException;
import com.sscoders.swarna.exceptionHnadling.CountryPersistenceException;
import com.sscoders.swarna.exceptionHnadling.InvalidCountryException;
import com.sscoders.swarna.exceptionHnadling.NoSuchElementException;
import com.sscoders.swarna.model.Country;
import com.sscoders.swarna.model.State;
import com.sscoders.swarna.repository.CountryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {

    Logger log = LoggerFactory.getLogger(CountryServiceImpl.class);

    private final CountryRepository countryRepository;

    public CountryServiceImpl(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    @Transactional
    public Country saveCountry(Country country) {
        if (country == null) {
            log.error("Attempted to save a null country");
            throw new IllegalArgumentException("Country cannot be null");
        }
        List<State> states = country.getStates() == null
                ? Collections.emptyList()
                : country.getStates();

        states.forEach(state -> {
            if (state.getStateName() == null || state.getStateName().trim().isEmpty()) {
                log.error("Invalid state found while saving country: {}", country.getCountryName());
                throw new InvalidCountryException("State name cannot be empty");
            }
            state.setCountry(country); // link back
        });

        log.info("Saving country: {} with {} states", country.getCountryName(), states.size());
        try {
            return countryRepository.save(country);
        } catch (Exception ex) {
            log.error("Failed to save country: {}", country.getCountryName(), ex);
            throw new CountryPersistenceException("Error occurred while saving country", ex);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Country> getAllCountries() {
        log.info("Fetching all districts from the database...");
        List<Country> countries = countryRepository.findAll();
        if (countries.isEmpty()){
            log.warn("No countries found in the database");
            throw new CountryNotFoundException("No countries available");
        }
        log.info("Fetched {} countries", countries.size());
        return countries;

    }

    @Override
    public Country getCountryById(Integer id) {
        log.info("Fetching country with ID: {}", id);
        return countryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Country not found with id: " + id));
    }

}
