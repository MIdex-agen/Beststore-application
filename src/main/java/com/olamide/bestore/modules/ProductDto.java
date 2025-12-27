package com.olamide.bestore.modules;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;


public class ProductDto {
    @NotEmpty (message = "The name is required")
    private String name;

    @NotEmpty (message = "The brand is required")
    private String brand;

    @NotEmpty (message = "The category is required")
    private String category;

    @Min(0)
        private double price;

    @Size(min = 20, message = "The description should not be less than 20 characters")
    @Size(max = 1000, message = "The description cannot exceed 1000 characters")
    private String description;

    private MultipartFile imagefile;

// The getters
    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public MultipartFile getImagefile() {
        return imagefile;
    }

  // The setters

    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImagefile(MultipartFile imagefile) {
        this.imagefile = imagefile;
    }
}
