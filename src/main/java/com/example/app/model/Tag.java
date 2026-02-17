package com.example.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Tag name cannot be blank")
    @Size(min = 1, max = 255, message = "Tag name must be between 1 and 255 characters")
    @Column(nullable = false, unique = true)
    private String name;

    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    public Tag() {}

    public Tag(String name, String category) {
        this.name = name;
        this.category = category;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}