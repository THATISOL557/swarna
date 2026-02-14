package com.sscoders.swarna.service;

import com.sscoders.swarna.model.Country;

import java.util.List;

public interface CountryService {
    public Country saveCountry(Country country);
    public List<Country> getAllCountries();
    public Country getCountryById(Integer id);
}
