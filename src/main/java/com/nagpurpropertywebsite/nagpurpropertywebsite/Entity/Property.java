package com.nagpurpropertywebsite.nagpurpropertywebsite.Entity;

import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Enumration.PlotType;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Enumration.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String propertyFor;
    private String propertyType;
    private Double price;
    private Double area;
    private Integer bedrooms;
    private Integer bathrooms;
    private String furnishing;

    @ElementCollection
    private List<String> amenities;

    private String address;
    private String locality;
    private String city;
    private String state;
    private String pincode;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String facing;
    private String dimension;

    private String buildUpArea;
    private String carpetArea;
    private String plotArea;
    private String ratePerSqft;
    private PlotType plotType;
    private String sevenTwelyDoucmnetImg;
    private String landMapImg;
    private String layoutMapImg;
    private String brokerage;
    private String videoUrl;

    private String ownerName;
    private String ownerPhone;
    private String ownerEmail;

    private LocalDateTime dateTime;

    @ElementCollection
    private List<String> images; // List of image URLs
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPropertyFor() {
        return propertyFor;
    }

    public void setPropertyFor(String propertyFor) {
        this.propertyFor = propertyFor;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public Integer getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(Integer bedrooms) {
        this.bedrooms = bedrooms;
    }

    public Integer getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(Integer bathrooms) {
        this.bathrooms = bathrooms;
    }

    public String getFurnishing() {
        return furnishing;
    }

    public void setFurnishing(String furnishing) {
        this.furnishing = furnishing;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getBuildUpArea() {
        return buildUpArea;
    }

    public void setBuildUpArea(String buildUpArea) {
        this.buildUpArea = buildUpArea;
    }

    public String getCarpetArea() {
        return carpetArea;
    }

    public void setCarpetArea(String carpetArea) {
        this.carpetArea = carpetArea;
    }

    public String getPlotArea() {
        return plotArea;
    }

    public void setPlotArea(String plotArea) {
        this.plotArea = plotArea;
    }

    public String getRatePerSqft() {
        return ratePerSqft;
    }

    public void setRatePerSqft(String ratePerSqft) {
        this.ratePerSqft = ratePerSqft;
    }

    public PlotType getPlotType() {
        return plotType;
    }

    public void setPlotType(PlotType plotType) {
        this.plotType = plotType;
    }

    public String getSevenTwelyDoucmnetImg() {
        return sevenTwelyDoucmnetImg;
    }

    public void setSevenTwelyDoucmnetImg(String sevenTwelyDoucmnetImg) {
        this.sevenTwelyDoucmnetImg = sevenTwelyDoucmnetImg;
    }

    public String getLandMapImg() {
        return landMapImg;
    }

    public void setLandMapImg(String landMapImg) {
        this.landMapImg = landMapImg;
    }

    public String getLayoutMapImg() {
        return layoutMapImg;
    }

    public void setLayoutMapImg(String layoutMapImg) {
        this.layoutMapImg = layoutMapImg;
    }

    public String getBrokerage() {
        return brokerage;
    }

    public void setBrokerage(String brokerage) {
        this.brokerage = brokerage;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFacing() {
        return facing;
    }

    public void setFacing(String facing) {
        this.facing = facing;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}

