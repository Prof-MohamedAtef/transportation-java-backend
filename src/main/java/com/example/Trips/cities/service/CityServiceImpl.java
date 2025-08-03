package com.example.Trips.cities.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Trips.cities.repository.CityRepository;
import com.example.Trips.joins.dto.CityLocationDTO;

@Service
public class CityServiceImpl implements CityService{

    private final CityRepository cityRepository;

    public CityServiceImpl(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @Override
    public List<CityLocationDTO> getAllCitiesWithLocations() {
        return cityRepository.fetchCitiesWithLocations();
    }
}