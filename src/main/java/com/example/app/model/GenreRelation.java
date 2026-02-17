package com.example.app.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

public class GenreRelation {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;
    
    @Column(name = "source_genre_id", nullable = false)
    private UUID sourceGenreId;
    
    @Column(name = "target_genre_id", nullable = false)
    private UUID targetGenreId;
    
    @Column(name = "relation_type", nullable = false)
    private String relationType;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_genre_id", insertable = false, updatable = false)
    private Genre sourceGenre;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_genre_id", insertable = false, updatable = false)
    private Genre targetGenre;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}