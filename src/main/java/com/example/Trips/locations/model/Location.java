package com.example.Trips.locations.model;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import com.example.Trips.cities.model.City;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "latitude") // match exact DB spelling (case-sensitive in some DBs like MySQL on Linux)
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "area_id")
    private String area_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", referencedColumnName = "id")
    private City city;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAreaId() { return area_id; }
    public void setAreaId(String areaId) { this.area_id = areaId; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
}
