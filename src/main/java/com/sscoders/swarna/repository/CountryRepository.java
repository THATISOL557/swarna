package com.sscoders.swarna.repository;

import com.sscoders.swarna.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Integer> {
}
