package com.example.Trips.locations.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Trips.common.dto.ApiResponse;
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
    public ResponseEntity<ApiResponse<Location>> addLocation(@RequestBody Location location) {
        try {
            Location savedLocation = locationRepository.save(location);
            ApiResponse<Location> response = new ApiResponse<>(
                    true,
                    201,
                    List.of(savedLocation),
                    "Location created successfully");
            return new ResponseEntity<ApiResponse<Location>>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            ApiResponse<Location> response = new ApiResponse<>(
                    false,
                    500,
                    null,
                    "Failed to create location");
            return new ResponseEntity<ApiResponse<Location>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}