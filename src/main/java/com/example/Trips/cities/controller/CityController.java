package com.example.Trips.cities.controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.Trips.cities.service.CityService;
import com.example.Trips.common.dto.ApiResponse;
import com.example.Trips.joins.dto.CityLocationDTO;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping("/with-locations")
    public ResponseEntity<ApiResponse<CityLocationDTO>> getCitiesWithLocations() {
        try {
            List<CityLocationDTO> data = cityService.getAllCitiesWithLocations();
            if (data.isEmpty()) {
                ApiResponse<CityLocationDTO> emptyResponse = new ApiResponse<>(
                        true,
                        204,
                        null,
                        "No cities found with locations");
                return new ResponseEntity<>(emptyResponse, HttpStatus.NO_CONTENT);
            }else {
                ApiResponse<CityLocationDTO> response = new ApiResponse<>(
                        true,
                        200,
                        data,
                        "Fetched cities with locations successfully");
                return new ResponseEntity<>(response, HttpStatus.OK);
            }
        } catch (Exception e) {
            ApiResponse<CityLocationDTO> errorResponse = new ApiResponse<>(
                    false,
                    500,
                    null,
                    "Failed to fetch data: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}