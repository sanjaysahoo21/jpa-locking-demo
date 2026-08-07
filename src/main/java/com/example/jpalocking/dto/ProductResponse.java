package com.example.jpalocking.dto;

public class ProductResponse {

    private Long id;
    private String name;
    private int stock;
    private Long version;

    public ProductResponse() {
    }

    public ProductResponse(Long id, String name, int stock, Long version) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.version = version;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}
