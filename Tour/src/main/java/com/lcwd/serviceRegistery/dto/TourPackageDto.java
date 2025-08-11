package com.lcwd.serviceRegistery.dto;

import jakarta.validation.constraints.NotBlank;

public class TourPackageDto {
    private Long id;

    @NotBlank(message = "Image URL cannot be blank")
    private String image;

    @NotBlank(message = "Discount cannot be blank")
    private String discountInPercentage;

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotBlank(message = "Duration cannot be blank")
    private String duration;

    @NotBlank(message = "Actual price cannot be blank")
    private String actualPrice;

    @NotBlank(message = "Discounted price cannot be blank")
    private String discountedPrice;

    // Constructors
    public TourPackageDto() {
    }

    public TourPackageDto(Long id, String image, String discountInPercentage, String title, 
                         String description, String duration, String actualPrice, String discountedPrice) {
        this.id = id;
        this.image = image;
        this.discountInPercentage = discountInPercentage;
        this.title = title;
        this.description = description;
        this.duration = duration;
        this.actualPrice = actualPrice;
        this.discountedPrice = discountedPrice;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDiscountInPercentage() {
        return discountInPercentage;
    }

    public void setDiscountInPercentage(String discountInPercentage) {
        this.discountInPercentage = discountInPercentage;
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

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getActualPrice() {
        return actualPrice;
    }

    public void setActualPrice(String actualPrice) {
        this.actualPrice = actualPrice;
    }

    public String getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(String discountedPrice) {
        this.discountedPrice = discountedPrice;
    }
}