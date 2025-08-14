package com.jccedano.shipping.data.model;

public class ProductDto {
    private Long id;
    private String name;
    private Double cost;
    private String description;
    private Long catalogProductId;

    public ProductDto(String name, Double cost, String description, Long catalogProductId) {
        this.name = name;
        this.cost = cost;
        this.description = description;
        this.catalogProductId = catalogProductId;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getCost() { return cost; }
    public String getDescription() { return description; }
    public Long getCatalogProductId() { return catalogProductId; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCost(Double cost) { this.cost = cost; }
    public void setDescription(String description) { this.description = description; }
    public void setCatalogProductId(Long catalogProductId) { this.catalogProductId = catalogProductId; }
}
