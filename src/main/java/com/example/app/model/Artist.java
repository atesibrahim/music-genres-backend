package com.example.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Artist name cannot be blank")
    @Size(min = 1, max = 255, message = "Artist name must be between 1 and 255 characters")
    @Column(nullable = false, unique = true)
    private String name;

    @Size(max = 2000, message = "Biography must not exceed 2000 characters")
    private String biography;

    @Size(max = 100, message = "Origin country must not exceed 100 characters")
    private String originCountry;

    private Integer birthYear;

    private Integer deathYear;

    private Boolean isActive = true;

    public Artist() {}

    public Artist(String name, String biography, String originCountry, Integer birthYear) {
        this.name = name;
        this.biography = biography;
        this.originCountry = originCountry;
        this.birthYear = birthYear;
        this.isActive = true;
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

    public Integer getDeathYear() {
        return deathYear;
    }

    public void setDeathYear(Integer deathYear) {
        this.deathYear = deathYear;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}