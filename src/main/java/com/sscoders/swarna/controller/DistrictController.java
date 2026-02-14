package com.sscoders.swarna.controller;

import com.sscoders.swarna.model.District;
import com.sscoders.swarna.service.DistrictService;
import com.sscoders.swarna.service.DistrictServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/district")
public class DistrictController {

    private final DistrictService districtService;

    public DistrictController(DistrictService districtService) {
        this.districtService = districtService;
    }

    @PostMapping
    public ResponseEntity<District> saveDistrict(@Valid @RequestBody District district){
        District addedDistrict = districtService.saveDistrict(district);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedDistrict);

    }

    @GetMapping("/all")
    public ResponseEntity<List<District>> fetchAllDistricts(){
        List<District> allDistricts = districtService.getAllDistricts();
        return ResponseEntity.ok().body(allDistricts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<District> getDistrictById(@Valid @PathVariable Integer id){
        District district = districtService.getDistrictById(id);
        return ResponseEntity.ok().body(district);
    }
}
