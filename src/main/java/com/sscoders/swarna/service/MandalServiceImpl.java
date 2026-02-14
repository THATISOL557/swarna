package com.sscoders.swarna.service;

import com.sscoders.swarna.exceptionHnadling.*;
import com.sscoders.swarna.model.Mandal;
import com.sscoders.swarna.model.Village;
import com.sscoders.swarna.repository.MandalRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class MandalServiceImpl implements MandalService{

    Logger log = LoggerFactory.getLogger(MandalServiceImpl.class);
    private final MandalRepository mandalRepository;

    public MandalServiceImpl(MandalRepository mandalRepository) {
        this.mandalRepository = mandalRepository;
    }

    @Override
    @Transactional
    public Mandal saveMandal(Mandal mandal){
        if(mandal == null){
            log.error("Attempted to save a null mandal");
            throw new IllegalArgumentException("Mandal cannot be null");
        }

        List<Village> villages = mandal.getVillages() == null
                ? Collections.emptyList()
                : mandal.getVillages();
        villages.forEach(village -> {
            if(village.getVillageName() ==null || village.getVillageName().trim().isEmpty()){
                log.error("Invalid village found while saving a mandal {}", village.getVillageName());
                throw new InvalidMandalException("Village name cannot be empty");
            }
            village.setMandal(mandal);
        });
        log.info("Saving mandal: {} with {} villages", mandal.getMandalName(), villages.size());
        try{
        return mandalRepository.save(mandal);
        } catch (Exception ex) {
            log.error("Failed to save mandal: {}", mandal.getMandalName(), ex);
            throw new MandaltPersistenceException("Error occurred while saving mandal");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Mandal> getAllMandals() {
        log.info("Fetching all mandals from the database...");
        List<Mandal> mandals = mandalRepository.findAll();
        if(mandals.isEmpty()){
            log.warn("No Mandals found in the database");
            throw new MandalNotFoundException("No mandals available");
        }
        return mandals;
    }
}
