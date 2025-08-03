package com.example.Trips.cities.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.Trips.cities.model.City;
import com.example.Trips.joins.dto.CityLocationDTO;

public interface CityRepository extends CrudRepository<City, Long> {

    @Query("SELECT new com.example.Trips.joins.dto.CityLocationDTO(" +
           "c.id, c.city_name, c.city_photo, c.trip_price, " +
            "l.id, l.latitude, l.longitude, l.area_id) " +
           "FROM City c JOIN c.locations l")
    List<CityLocationDTO> fetchCitiesWithLocations();

}
