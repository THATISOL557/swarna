package com.sscoders.swarna.controller;

import com.sscoders.swarna.model.Mandal;
import com.sscoders.swarna.service.MandalServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mandal")
public class MandalController {

    private final MandalServiceImpl mandalServiceImpl;

    public MandalController(MandalServiceImpl mandalServiceImpl) {
        this.mandalServiceImpl = mandalServiceImpl;
    }

    @PostMapping
    public ResponseEntity<Mandal> addMandal(@Valid @RequestBody Mandal mandal){
        Mandal addedMandal = mandalServiceImpl.saveMandal(mandal);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedMandal);
    }

    @GetMapping("/")
    public ResponseEntity<List<Mandal>> fetchAllMandals(){
        List<Mandal> allMandals = mandalServiceImpl.getAllMandals();
        return ResponseEntity.ok().body(allMandals);
    }
}

