package com.sscoders.swarna.service;

import com.sscoders.swarna.exceptionHnadling.DistrictNotFoundException;
import com.sscoders.swarna.exceptionHnadling.DistrictPersistenceException;
import com.sscoders.swarna.exceptionHnadling.InvalidDistrictException;
import com.sscoders.swarna.exceptionHnadling.NoSuchElementException;
import com.sscoders.swarna.model.District;
import com.sscoders.swarna.model.Mandal;
import com.sscoders.swarna.repository.DistrictRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class DistrictServiceImpl implements DistrictService{

    Logger log = LoggerFactory.getLogger(DistrictServiceImpl.class);
    private final DistrictRepository districtRepository;

    public DistrictServiceImpl(DistrictRepository districtRepository) {
        this.districtRepository = districtRepository;
    }

    @Override
    @Transactional
    public District saveDistrict(District district){
        if (district == null) {
            log.error("Attempted to save a null district");
            throw new IllegalArgumentException("District cannot be null");
        }

        List<Mandal> mandals = district.getMandals() ==null
                ? Collections.emptyList()
                : district.getMandals();

        mandals.forEach(mandal ->{
           if(mandal.getMandalName() ==null || mandal.getMandalName().trim().isEmpty()){
               log.error("Invalid mandal found while saving district: {}", mandal.getMandalName());
               throw new InvalidDistrictException("Mandal name cannot be empty");
           }
           mandal.setDistrict(district);
        });
        log.info("Saving district: {} with {} mandals", district.getDistrictName(), mandals.size());
       try {
        return districtRepository.save(district);
       } catch (Exception ex) {
           log.error("Failed to save district: {}", district.getDistrictName(), ex);
           throw new DistrictPersistenceException("Error occurred while saving district");
       }
    }

    @Override
    @Transactional(readOnly = true)
    public List<District> getAllDistricts() {
        log.info("Fetching all districts from the database...");
        List<District> districts = districtRepository.findAll();
        if(districts.isEmpty()){
            log.warn("No districts found in the database");
            throw new DistrictNotFoundException("No districts available");
        }
        return districts;
    }

    @Override
    public District getDistrictById(Integer id) {
        return districtRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("District not found with id: "+id));
    }
}
