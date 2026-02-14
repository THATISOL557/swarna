package com.sscoders.swarna.service;

import com.sscoders.swarna.model.Mandal;

import java.util.List;

public interface MandalService {
    public Mandal saveMandal(Mandal mandal);
    public List<Mandal> getAllMandals();
}
