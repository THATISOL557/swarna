package com.sscoders.swarna.service;

import com.sscoders.swarna.exceptionHnadling.*;
import com.sscoders.swarna.model.Country;
import com.sscoders.swarna.model.District;
import com.sscoders.swarna.model.State;
import com.sscoders.swarna.repository.CountryRepository;
import com.sscoders.swarna.repository.StateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class StateServiceImpl implements StateService{

    Logger log = LoggerFactory.getLogger(StateServiceImpl.class);
    private final StateRepository stateRepository;
    private final CountryRepository countryRepository;

    public StateServiceImpl(StateRepository stateRepository, CountryRepository countryRepository) {
        this.stateRepository = stateRepository;
        this.countryRepository = countryRepository;
    }

    @Override
    @Transactional
    public State saveState(State state) {
        if (state == null) {
            log.error("Attempted to save a null state");
            throw new IllegalArgumentException("State cannot be null");
        }

        // Ensure valid country exists for this state
        if (state.getCountry() != null && state.getCountry().getId() != null) {
            Country existingCountry = countryRepository.findById(state.getCountry().getId())
                    .orElseThrow(() -> new InvalidStateException("Invalid country ID"));
            state.setCountry(existingCountry);
        } else {
            log.error("Country must be provided when saving state: {}", state.getStateName());
            throw new InvalidStateException("Country is required for a state");
        }

        // Process districts
        List<District> districts = state.getDistricts() == null
                ? Collections.emptyList()
                : state.getDistricts();

        districts.forEach(district -> {
            if (district.getDistrictName() == null || district.getDistrictName().trim().isEmpty()) {
                log.error("Invalid district found while saving state: {}", state.getStateName());
                throw new InvalidStateException("District name cannot be empty");
            }
            district.setState(state); // link back to parent
        });

        log.info("Saving state: {} with {} districts", state.getStateName(), districts.size());
        try {
            return stateRepository.save(state);
        } catch (Exception ex) {
            log.error("Failed to save state: {}", state.getStateName(), ex);
            throw new StatePersistenceException("Error occurred while saving state");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<State> fetchAllStates() {
        log.info("Fetching all states from the database...");

        List<State> states = stateRepository.findAll();

        if (states.isEmpty()) {
            log.warn("No states found in the database");
            throw new StateNotFoundException("No states available");
        }

        log.info("Fetched {} states", states.size());
        return states;
    }

    @Override
    public State getStateById(Integer id) {
        log.info("Fetching state with Id: {}", id);
        return stateRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("State not found with id: "+id));
    }

}
