package com.example.Trips.cities.model;

import java.util.ArrayList;
import java.util.List;
import com.example.Trips.locations.model.Location;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cities")
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "city_name")
    private String city_name;

    @Column(name = "city_photo")
    private String city_photo;

    @Column(name = "trip_price")
    private Double trip_price;

    @OneToMany(mappedBy = "city", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Location> locations = new ArrayList<>();

    // Getters and setters

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCityName() {
        return city_name;
    }
    public void setCityName(String cityName) {
        this.city_name = cityName;
    }
    public String getCityPhoto() {
        return city_photo;
    }
    public void setCityPhoto(String cityPhoto) {
        this.city_photo = cityPhoto;
    }
    public Double getTripPrice() {
        return trip_price;
    }
    public void setTripPrice(Double tripPrice) {
        this.trip_price = tripPrice;
    }
}
