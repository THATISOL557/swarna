package com.sscoders.swarna.service;

import com.sscoders.swarna.model.District;

import java.util.List;

public interface DistrictService {
    public District saveDistrict(District district);
    public List<District> getAllDistricts();
    public District getDistrictById(Integer id);
}
