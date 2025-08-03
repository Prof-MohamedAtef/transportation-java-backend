package com.example.Trips.locations.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Trips.locations.model.Location;
import com.example.Trips.locations.repository.LocationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
     private LocationRepository locationRepository;

     @GetMapping
     public List<Location> getAllLocations() {
         return locationRepository.findAll();
     }

     @PostMapping
     public Location addLocation(@RequestBody Location location) {
         return locationRepository.save(location);
     }
}