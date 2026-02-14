package com.sscoders.swarna.service;

import com.sscoders.swarna.model.State;

import java.util.List;

public interface StateService {
    public State saveState(State state);
    public List<State> fetchAllStates();
    public State getStateById(Integer id);
}
