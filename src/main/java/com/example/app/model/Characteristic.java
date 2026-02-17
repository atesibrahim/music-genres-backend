package com.example.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public class Characteristic {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Characteristic name cannot be blank")
    @Size(min = 1, max = 255, message = "Characteristic name must be between 1 and 255 characters")
    @Column(nullable = false, unique = true)
    private String name;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    public Characteristic() {}

    public Characteristic(String name, String description) {
        this.name = name;
        this.description = description;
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
}