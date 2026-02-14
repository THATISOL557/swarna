package com.sscoders.swarna.controller;

import com.sscoders.swarna.model.State;
import com.sscoders.swarna.service.StateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/state")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @PostMapping
    public ResponseEntity<State> addState(@Valid @RequestBody State state){
        State addedState = stateService.saveState(state);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedState);
    }

    @GetMapping("/all")
    public ResponseEntity<List<State>> getAllStates(){
        List<State> states = stateService.fetchAllStates();
        return ResponseEntity.ok().body(states);
    }

    @GetMapping("/{id}")
    public ResponseEntity<State> getCountryById(@Valid @PathVariable Integer id) {
        State state = stateService.getStateById(id);
        return ResponseEntity.ok().body(state);
    }

}
