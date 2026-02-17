package com.example.app.dto;

import java.util.UUID;

public class ArtistDTO {
    private UUID id;
    private String name;
    private String biography;
    private String originCountry;
    private Integer birthYear;

    public ArtistDTO() {}

    public ArtistDTO(UUID id, String name, String biography, String originCountry, Integer birthYear) {
        this.id = id;
        this.name = name;
        this.biography = biography;
        this.originCountry = originCountry;
        this.birthYear = birthYear;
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

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public String getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }
}