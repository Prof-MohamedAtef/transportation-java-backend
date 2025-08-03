package com.example.Trips.joins.dto;

public class CityLocationDTO {
   private Long cityId;
    private String cityName;
    private String cityPhoto;
    private Double tripPrice;

    private Long locationId;
    private Double latitude;
    private Double longitude;
    private String areaId;

    public CityLocationDTO(Long cityId, String cityName, String cityPhoto, Double tripPrice,
                           Long locationId, Double latitude, Double longitude, String areaId) {
        this.cityId = cityId;
        this.cityName = cityName;
        this.cityPhoto = cityPhoto;
        this.tripPrice = tripPrice;
        this.locationId = locationId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.areaId = areaId;
    }

    public Long getCityId() {
        return cityId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCityPhoto() {
        return cityPhoto;
    }

    public void setCityPhoto(String cityPhoto) {
        this.cityPhoto = cityPhoto;
    }

    public Double getTripPrice() {
        return tripPrice;
    }

    public void setTripPrice(Double tripPrice) {
        this.tripPrice = tripPrice;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }
}