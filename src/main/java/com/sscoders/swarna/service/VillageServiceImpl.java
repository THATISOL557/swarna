package com.sscoders.swarna.service;

import com.sscoders.swarna.exceptionHnadling.VillageNotFoundException;
import com.sscoders.swarna.exceptionHnadling.VillagePersistenceException;
import com.sscoders.swarna.model.Village;
import com.sscoders.swarna.repository.VillageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VillageServiceImpl implements VillageService{
    Logger log = LoggerFactory.getLogger(VillageServiceImpl.class);
    public VillageRepository villageRepository;

    public VillageServiceImpl(VillageRepository villageRepository) {
        this.villageRepository = villageRepository;
    }
    @Override 
    @Transactional
    public Village saveVillage(Village village){
        if(village ==null){
            log.error("Attempted to save a null village");
            throw new IllegalArgumentException("Village cannot be null");
        }
        log.info("Saving a village: {} ", village.getVillageName());
      try {
        return villageRepository.save(village);
      } catch (Exception ex) {
          log.error("Failed to save village: {}", village.getVillageName(), ex);
          throw new VillagePersistenceException("Error occurred while saving village");
      }

    }

    @Override
    @Transactional(readOnly = true)
    public List<Village> getVillages() {
        log.info("Fetching all villages from the database...");
        List<Village> villages = villageRepository.findAll();
        if(villages.isEmpty()){
            log.warn("No Villages found in the database");
            throw new VillageNotFoundException("No villages available");
        }
        return villages;
    }
}

