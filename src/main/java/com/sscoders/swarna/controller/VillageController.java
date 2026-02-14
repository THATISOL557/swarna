package com.sscoders.swarna.controller;

import com.sscoders.swarna.model.Village;
import com.sscoders.swarna.service.VillageServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/village")
public class VillageController {

    private final VillageServiceImpl villageServiceImpl;

    public VillageController(VillageServiceImpl villageServiceImpl) {
        this.villageServiceImpl = villageServiceImpl;
    }

    @PostMapping("/")
    public ResponseEntity<Village> saveVillage(@Valid @RequestBody Village village){
        Village addedVillage = villageServiceImpl.saveVillage(village);
        return ResponseEntity.ok().body(addedVillage);
    }

    @GetMapping("/villages")
    public ResponseEntity<List<Village>> villages (){
        List<Village> allVillages = villageServiceImpl.getVillages();
        return ResponseEntity.ok().body(allVillages);
    }
}
