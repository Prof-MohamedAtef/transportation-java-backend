package com.example.Trips.cities.service;

import java.util.List;

import com.example.Trips.joins.dto.CityLocationDTO;

public interface CityService {
    List<CityLocationDTO> getAllCitiesWithLocations();
}
