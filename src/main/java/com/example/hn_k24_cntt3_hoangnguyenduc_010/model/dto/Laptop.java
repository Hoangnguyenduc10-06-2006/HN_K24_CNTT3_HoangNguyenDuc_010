package com.example.hn_k24_cntt3_hoangnguyenduc_010.model.dto;

import jakarta.validation.constraints.NotNull;

public class Laptop {
    @NotNull(message = "không được bỏ trống")
    private Long id;
    private String modelName;
    private String brand;
    private Double price;
    private Integer quantity;

    public Laptop(Long id, String modelName, String brand, Double price, Integer quantity) {
        this.id = id;
        this.modelName = modelName;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
    }

    public Laptop() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
