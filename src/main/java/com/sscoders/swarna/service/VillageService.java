package com.sscoders.swarna.service;

import com.sscoders.swarna.model.Village;

import java.util.List;

public interface VillageService {
    public Village saveVillage(Village village);
    public List<Village> getVillages();
}
