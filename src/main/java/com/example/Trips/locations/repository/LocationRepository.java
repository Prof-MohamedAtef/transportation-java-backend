package com.example.Trips.locations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Trips.locations.model.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
}