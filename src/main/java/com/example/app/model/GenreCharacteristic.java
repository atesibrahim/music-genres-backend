package com.example.app.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

public class GenreCharacteristic {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;
    
    @Column(name = "genre_id", nullable = false)
    private UUID genreId;
    
    @Column(name = "characteristic_id", nullable = false)
    private UUID characteristicId;
    
    @Column(name = "intensity_level")
    private Integer intensityLevel;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id", insertable = false, updatable = false)
    private Genre genre;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "characteristic_id", insertable = false, updatable = false)
    private Characteristic characteristic;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}