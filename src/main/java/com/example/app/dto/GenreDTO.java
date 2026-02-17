package com.example.app.dto;

import java.util.UUID;

public class GenreDTO {
    private UUID id;
    private String name;
    private String description;
    private String originCountry;
    private Integer foundedYear;

    public GenreDTO() {}

    public GenreDTO(UUID id, String name, String description, String originCountry, Integer foundedYear) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.originCountry = originCountry;
        this.foundedYear = foundedYear;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public Integer getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(Integer foundedYear) {
        this.foundedYear = foundedYear;
    }
}