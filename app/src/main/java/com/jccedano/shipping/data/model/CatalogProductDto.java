package com.jccedano.shipping.data.model;

import java.util.List;

public class CatalogProductDto {
    private Long id;
    private String name;
    private String description;
    private Double height;
    private Double length;
    private Double width;

    // Agregamos la lista de productos
    private List<ProductDto> products;

    public CatalogProductDto(Long id, String name, String description, Double height, Double length, Double width) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.height = height;
        this.length = length;
        this.width = width;
        this.products = null; // o new ArrayList<>(); si prefieres lista vacía
    }

    // Getters y Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getHeight() { return height; }
    public Double getLength() { return length; }
    public Double getWidth() { return width; }
    public List<ProductDto> getProducts() { return products; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setHeight(Double height) { this.height = height; }
    public void setLength(Double length) { this.length = length; }
    public void setWidth(Double width) { this.width = width; }
    public void setProducts(List<ProductDto> products) { this.products = products; }
}
